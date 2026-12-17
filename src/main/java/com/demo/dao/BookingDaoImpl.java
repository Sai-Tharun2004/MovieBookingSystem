package com.demo.dao;

import com.demo.exceptions.BookingException;
import com.demo.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class BookingDaoImpl implements BookingDao {
    private static final String BOOKING_SELECT="SELECT b.*,u.name AS customer,u.email,m.title,t.name AS theater,t.location,s.name AS screen,"
        +"sh.start_time,sh.end_time,r.id AS review_id,r.status AS review_status,r.rating,r.comment,"
        +"(b.status='CONFIRMED' AND sh.start_time>NOW()) AS cancellable,"
        +"(b.status='CONFIRMED' AND sh.end_time<=NOW() AND r.id IS NULL) AS reviewable "
        +"FROM bookings b JOIN users u ON u.id=b.user_id JOIN shows sh ON sh.id=b.show_id "
        +"JOIN movies m ON m.id=sh.movie_id JOIN screens s ON s.id=sh.screen_id JOIN theaters t ON t.id=s.theater_id "
        +"LEFT JOIN reviews r ON r.booking_id=b.id";
    public Set<String> occupiedSeats(int show) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            Set<String> labels=new HashSet<>();
            for(Map<String,Object> row:Sql.rows(c,"SELECT seat_label FROM booked_seats WHERE show_id=?",show)) labels.add((String)row.get("seat_label"));
            return labels;
        }
    }
    public int book(int user,int show,List<String> seats) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                // Lock the show and its related rows, then check time, capacity and price in the DB.
                Map<String,Object> sh=Sql.one(c,CatalogDaoImpl.SHOW_SELECT+" WHERE sh.id=? FOR UPDATE",show);
                if(sh==null || !Sql.truth(sh.get("movie_active")) || !Sql.truth(sh.get("theater_active"))
                   || !Sql.truth(sh.get("upcoming"))) throw new BookingException("This show is no longer available.");
                Set<String> valid=new HashSet<>();
                for(int r=0;r<Sql.integer(sh,"row_count");r++) for(int i=1;i<=Sql.integer(sh,"seats_per_row");i++) valid.add(""+(char)('A'+r)+i);
                if(seats.isEmpty() || seats.size()>10 || !valid.containsAll(seats) || new HashSet<>(seats).size()!=seats.size())
                    throw new BookingException("Select 1 to 10 valid, different seats.");
                for(String seat:seats) if(Sql.one(c,"SELECT seat_label FROM booked_seats WHERE show_id=? AND seat_label=? FOR UPDATE",show,seat)!=null)
                    throw new BookingException("Seat "+seat+" is no longer available. Please select again.");
                BigDecimal total=((BigDecimal)sh.get("price")).multiply(BigDecimal.valueOf(seats.size()));
                int id;
                try(PreparedStatement p=c.prepareStatement("INSERT INTO bookings(user_id,show_id,seat_labels,seat_count,total) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
                    p.setInt(1,user);p.setInt(2,show);p.setString(3,String.join(", ",seats));p.setInt(4,seats.size());p.setBigDecimal(5,total);p.executeUpdate();
                    try(ResultSet r=p.getGeneratedKeys()){if(!r.next())throw new SQLException("No booking ID returned");id=r.getInt(1);}
                }
                for(String seat:seats) Sql.update(c,"INSERT INTO booked_seats(show_id,seat_label,booking_id) VALUES(?,?,?)",show,seat,id);
                c.commit(); return id;
            }catch(SQLException|RuntimeException e){c.rollback();if(e instanceof SQLException && ((SQLException)e).getErrorCode()==1062)throw new BookingException("A seat was just booked. Choose again.");throw e;}
        }
    }
    public List<Map<String,Object>> bookings(Integer user) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return user==null?Sql.rows(c,BOOKING_SELECT+" ORDER BY b.id DESC"):Sql.rows(c,BOOKING_SELECT+" WHERE b.user_id=? ORDER BY b.id DESC",user);
        }
    }
    public Map<String,Object> booking(int id,int user) throws SQLException {
        try(Connection c=DBConnection.getConnection()){return Sql.one(c,BOOKING_SELECT+" WHERE b.id=? AND b.user_id=?",id,user);}
    }
    public void cancel(int user,int booking) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                Map<String,Object> b=Sql.one(c,"SELECT b.id,b.status,(sh.start_time>NOW()) AS upcoming FROM bookings b JOIN shows sh ON sh.id=b.show_id WHERE b.id=? AND b.user_id=? FOR UPDATE",booking,user);
                if(b==null || !"CONFIRMED".equals(b.get("status")) || !Sql.truth(b.get("upcoming")))throw new BookingException("Only your confirmed upcoming bookings may be cancelled.");
                Sql.update(c,"DELETE FROM booked_seats WHERE booking_id=?",booking);
                Sql.update(c,"UPDATE bookings SET status='CANCELLED',cancelled_at=NOW() WHERE id=?",booking);
                c.commit();
            }catch(SQLException|RuntimeException e){c.rollback();throw e;}
        }
    }
    public void review(int user,int booking,int rating,String comment) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                Map<String,Object> b=Sql.one(c,"SELECT b.id,b.status,(sh.end_time<=NOW()) AS ended FROM bookings b JOIN shows sh ON sh.id=b.show_id WHERE b.id=? AND b.user_id=? FOR UPDATE",booking,user);
                if(b==null||!"CONFIRMED".equals(b.get("status"))||!Sql.truth(b.get("ended"))) throw new BookingException("Reviews are available only after your confirmed show ends.");
                if(Sql.one(c,"SELECT id FROM reviews WHERE booking_id=?",booking)!=null)throw new BookingException("You already reviewed this booking.");
                Sql.update(c,"INSERT INTO reviews(booking_id,rating,comment) VALUES(?,?,?)",booking,rating,comment);
                c.commit();
            }catch(SQLException|RuntimeException e){c.rollback();throw e;}
        }
    }
    public List<Map<String,Object>> reviews() throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return Sql.rows(c,"SELECT r.*,u.name AS customer,m.title FROM reviews r JOIN bookings b ON b.id=r.booking_id JOIN users u ON u.id=b.user_id JOIN shows sh ON sh.id=b.show_id JOIN movies m ON m.id=sh.movie_id ORDER BY r.created_at DESC");
        }
    }
    public void moderate(int review,String status) throws SQLException {
        try(Connection c=DBConnection.getConnection()){if(Sql.update(c,"UPDATE reviews SET status=? WHERE id=?",status,review)==0)throw new BookingException("Review not found or unchanged.");}
    }
    public Map<String,Object> statistics() throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return Sql.one(c,"SELECT (SELECT COUNT(*) FROM users WHERE role='USER') AS users,"
               +"(SELECT COUNT(*) FROM movies WHERE active=1) AS movies,(SELECT COUNT(*) FROM theaters WHERE active=1) AS theaters,"
               +"(SELECT COUNT(*) FROM shows WHERE start_time>NOW()) AS shows,(SELECT COUNT(*) FROM bookings WHERE status='CONFIRMED') AS bookings,"
               +"(SELECT COALESCE(SUM(total),0) FROM bookings WHERE status='CONFIRMED') AS revenue,(SELECT COUNT(*) FROM reviews WHERE status='PENDING') AS reviews");
        }
    }
}
