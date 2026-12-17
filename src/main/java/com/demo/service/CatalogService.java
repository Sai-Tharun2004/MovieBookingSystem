package com.demo.service;
import com.demo.model.Movie;
import java.sql.SQLException;
import java.util.*;
public interface CatalogService {
    List<Movie> movies(boolean admin) throws SQLException;
    Movie movie(int id,boolean admin) throws SQLException;
    List<Map<String,Object>> theatersForMovie(int movie) throws SQLException;
    List<Map<String,Object>> theaters() throws SQLException;
    List<Map<String,Object>> screens() throws SQLException;
    List<Map<String,Object>> shows(Integer movie,Integer theater,boolean future) throws SQLException;
    Map<String,Object> show(int id) throws SQLException;
    List<Map<String,Object>> approvedReviews(int movie) throws SQLException;
    void saveMovie(int id,String title,String genre,String language,String duration,String description,String poster) throws SQLException;
    void movieActive(int id,boolean active) throws SQLException;
    void saveTheater(int id,String name,String location) throws SQLException;
    void theaterActive(int id,boolean active) throws SQLException;
    void addScreen(String theater,String name,String rows,String seats) throws SQLException;
    void addShow(String movie,String screen,String start,String price) throws SQLException;
}
