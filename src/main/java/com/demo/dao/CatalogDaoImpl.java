package com.demo.dao;

import com.demo.exceptions.BookingException;
import com.demo.model.Movie;
import com.demo.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class CatalogDaoImpl implements CatalogDao {
    static final String SHOW_SELECT="SELECT sh.id,sh.movie_id,sh.screen_id,sh.start_time,sh.end_time,sh.price, "
        +"m.title,m.active AS movie_active,t.id AS theater_id,t.name AS theater,t.location,t.active AS theater_active,"
        +"s.name AS screen,s.row_count,s.seats_per_row,"
        +"(sh.start_time>NOW()) AS upcoming FROM shows sh JOIN movies m ON m.id=sh.movie_id "
        +"JOIN screens s ON s.id=sh.screen_id JOIN theaters t ON t.id=s.theater_id";
    private Movie map(ResultSet r) throws SQLException {
        return new Movie(r.getInt("id"),r.getString("title"),r.getString("genre"),r.getString("language"),
            r.getInt("duration"),r.getString("description"),r.getString("poster_url"),r.getBoolean("active"));
    }
    public List<Movie> movies(boolean all) throws SQLException {
        try(Connection c=DBConnection.getConnection();
            PreparedStatement p=c.prepareStatement("SELECT * FROM movies"+(all?"":" WHERE active=1")+" ORDER BY id DESC");
            ResultSet r=p.executeQuery()){
            List<Movie> list=new ArrayList<>(); while(r.next()) list.add(map(r)); return list;
        }
    }
    public Movie movie(int id,boolean all) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=Sql.prepare(c,"SELECT * FROM movies WHERE id=?"+(all?"":" AND active=1"),id);
            ResultSet r=p.executeQuery()){ return r.next()?map(r):null; }
    }
    public List<Map<String,Object>> theatersForMovie(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return Sql.rows(c,"SELECT DISTINCT t.id,t.name,t.location FROM theaters t JOIN screens s ON s.theater_id=t.id "
                +"JOIN shows sh ON sh.screen_id=s.id JOIN movies m ON m.id=sh.movie_id WHERE m.id=? AND m.active=1 AND t.active=1 AND sh.start_time>NOW() ORDER BY t.name",id);
        }
    }
    public List<Map<String,Object>> theaters() throws SQLException {
        try(Connection c=DBConnection.getConnection()){return Sql.rows(c,"SELECT * FROM theaters ORDER BY name");}
    }
    public List<Map<String,Object>> screens() throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return Sql.rows(c,"SELECT s.*,t.name AS theater,t.active FROM screens s JOIN theaters t ON t.id=s.theater_id ORDER BY t.name,s.name");
        }
    }
    public List<Map<String,Object>> shows(Integer movie,Integer theater,boolean future) throws SQLException {
        StringBuilder query=new StringBuilder(SHOW_SELECT+" WHERE 1=1"); List<Object> args=new ArrayList<>();
        if(movie!=null){query.append(" AND m.id=?");args.add(movie);}
        if(theater!=null){query.append(" AND t.id=?");args.add(theater);}
        if(future)query.append(" AND sh.start_time>NOW() AND m.active=1 AND t.active=1");
        query.append(" ORDER BY sh.start_time");
        try(Connection c=DBConnection.getConnection()){return Sql.rows(c,query.toString(),args.toArray());}
    }
    public Map<String,Object> show(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection()){return Sql.one(c,SHOW_SELECT+" WHERE sh.id=?",id);}
    }
    public List<Map<String,Object>> approvedReviews(int movie) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            return Sql.rows(c,"SELECT r.rating,r.comment,r.created_at,u.name FROM reviews r JOIN bookings b ON b.id=r.booking_id "
                +"JOIN shows sh ON sh.id=b.show_id JOIN users u ON u.id=b.user_id WHERE sh.movie_id=? AND r.status='APPROVED' ORDER BY r.created_at DESC",movie);
        }
    }
    public void saveMovie(int id,String title,String genre,String language,int duration,String description,String poster) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            if(id==0) Sql.update(c,"INSERT INTO movies(title,genre,language,duration,description,poster_url) VALUES(?,?,?,?,?,?)",title,genre,language,duration,description,poster);
            else if(Sql.update(c,"UPDATE movies SET title=?,genre=?,language=?,duration=?,description=?,poster_url=? WHERE id=?",title,genre,language,duration,description,poster,id)==0)
                throw new BookingException("Movie not found or unchanged.");
        }
    }
    public void setMovieActive(int id,boolean active) throws SQLException {
        try(Connection c=DBConnection.getConnection()){Sql.update(c,"UPDATE movies SET active=? WHERE id=?",active,id);}
    }
    public void saveTheater(int id,String name,String location) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            if(id==0) Sql.update(c,"INSERT INTO theaters(name,location) VALUES(?,?)",name,location);
            else Sql.update(c,"UPDATE theaters SET name=?,location=? WHERE id=?",name,location,id);
        }
    }
    public void setTheaterActive(int id,boolean active) throws SQLException {
        try(Connection c=DBConnection.getConnection()){Sql.update(c,"UPDATE theaters SET active=? WHERE id=?",active,id);}
    }
    public void addScreen(int theater,String name,int rows,int seats) throws SQLException {
        try(Connection c=DBConnection.getConnection()){Sql.update(c,"INSERT INTO screens(theater_id,name,row_count,seats_per_row) VALUES(?,?,?,?)",theater,name,rows,seats);}
    }
    public void addShow(int movie,int screen,LocalDateTime start,BigDecimal price) throws SQLException {
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                // Serialize scheduling on each screen. Duration is snapshotted in end_time.
                Map<String,Object> s=Sql.one(c,"SELECT s.id,t.active FROM screens s JOIN theaters t ON t.id=s.theater_id WHERE s.id=? FOR UPDATE",screen);
                Map<String,Object> m=Sql.one(c,"SELECT duration,active FROM movies WHERE id=? FOR UPDATE",movie);
                if(s==null||m==null||!Sql.truth(s.get("active"))||!Sql.truth(m.get("active"))) throw new BookingException("Choose an active movie and screen.");
                if(Sql.one(c,"SELECT 1 AS valid WHERE ?>NOW()",start)==null) throw new BookingException("Show must start in the future.");
                LocalDateTime end=start.plusMinutes(Sql.integer(m,"duration"));
                if(Sql.one(c,"SELECT id FROM shows WHERE screen_id=? AND start_time<? AND end_time>? LIMIT 1 FOR UPDATE",screen,end,start)!=null)
                    throw new BookingException("That screen already has an overlapping show.");
                Sql.update(c,"INSERT INTO shows(movie_id,screen_id,start_time,end_time,price) VALUES(?,?,?,?,?)",movie,screen,start,end,price);
                c.commit();
            }catch(SQLException|RuntimeException e){c.rollback();throw e;}
        }
    }
}
