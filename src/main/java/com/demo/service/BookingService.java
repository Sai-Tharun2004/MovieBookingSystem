package com.demo.service;
import com.demo.model.Seat;
import java.util.*;
import java.sql.SQLException;
public interface BookingService {
    List<List<Seat>> layout(int show,Map<String,Object> info) throws SQLException;
    int book(int user,int show,String[] seats) throws SQLException;
    List<Map<String,Object>> bookings(Integer user) throws SQLException;
    Map<String,Object> booking(int id,int user) throws SQLException;
    void cancel(int user,int booking) throws SQLException;
    void review(int user,int booking,String rating,String comment) throws SQLException;
    List<Map<String,Object>> reviews() throws SQLException;
    void moderate(int review,String status) throws SQLException;
    Map<String,Object> statistics() throws SQLException;
}
