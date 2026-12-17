package com.demo.service;
import com.demo.dao.*;
import com.demo.exceptions.BookingException;
import com.demo.model.Seat;
import java.sql.SQLException;
import java.util.*;
public class BookingServiceImpl implements BookingService {
    private final BookingDao dao=new BookingDaoImpl();
    public List<List<Seat>> layout(int show,Map<String,Object> info) throws SQLException {
        Set<String> occupied=dao.occupiedSeats(show);List<List<Seat>> layout=new ArrayList<>();
        int rows=((Number)info.get("row_count")).intValue(), cols=((Number)info.get("seats_per_row")).intValue();
        for(int r=0;r<rows;r++){
            List<Seat> line=new ArrayList<>();
            for(int i=1;i<=cols;i++){String label=""+(char)('A'+r)+i;line.add(new Seat(label,occupied.contains(label)));}
            layout.add(line);
        }
        return layout;
    }
    public int book(int user,int show,String[] seats) throws SQLException {
        if(seats==null || seats.length==0 || seats.length>10)throw new BookingException("Select 1 to 10 seats.");
        return dao.book(user,show,List.of(seats));
    }
    public List<Map<String,Object>> bookings(Integer user) throws SQLException {return dao.bookings(user);}
    public Map<String,Object> booking(int id,int user) throws SQLException {Map<String,Object> b=dao.booking(id,user);if(b==null)throw new BookingException("Booking not found.");return b;}
    public void cancel(int user,int booking) throws SQLException {dao.cancel(user,booking);}
    public void review(int user,int booking,String rating,String comment) throws SQLException {dao.review(user,booking,Input.number(rating,1,5,"Rating"),Input.text(comment,1000,"Review"));}
    public List<Map<String,Object>> reviews() throws SQLException {return dao.reviews();}
    public void moderate(int review,String status) throws SQLException {
        if(!Set.of("APPROVED","REJECTED").contains(status==null?"":status))throw new BookingException("Invalid review status.");
        dao.moderate(review,status);
    }
    public Map<String,Object> statistics() throws SQLException {return dao.statistics();}
}
