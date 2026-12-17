package com.demo.dao;
import java.sql.SQLException;
import java.util.*;
public interface BookingDao {
    Set<String> occupiedSeats(int show) throws SQLException;
    int book(int user,int show,List<String> seats) throws SQLException;
    List<Map<String,Object>> bookings(Integer user) throws SQLException;
    Map<String,Object> booking(int id,int user) throws SQLException;
    void cancel(int user,int booking) throws SQLException;
    void review(int user,int booking,int rating,String comment) throws SQLException;
    List<Map<String,Object>> reviews() throws SQLException;
    void moderate(int review,String status) throws SQLException;
    Map<String,Object> statistics() throws SQLException;
}
