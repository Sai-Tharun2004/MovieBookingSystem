package com.demo.dao;
import com.demo.model.Movie;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.SQLException;
import java.util.*;
public interface CatalogDao {
    List<Movie> movies(boolean all) throws SQLException;
    Movie movie(int id,boolean all) throws SQLException;
    List<Map<String,Object>> theatersForMovie(int id) throws SQLException;
    List<Map<String,Object>> theaters() throws SQLException;
    List<Map<String,Object>> screens() throws SQLException;
    List<Map<String,Object>> shows(Integer movie,Integer theater,boolean future) throws SQLException;
    Map<String,Object> show(int id) throws SQLException;
    List<Map<String,Object>> approvedReviews(int movie) throws SQLException;
    void saveMovie(int id,String title,String genre,String language,int duration,String description,String poster) throws SQLException;
    void setMovieActive(int id,boolean active) throws SQLException;
    void saveTheater(int id,String name,String location) throws SQLException;
    void setTheaterActive(int id,boolean active) throws SQLException;
    void addScreen(int theater,String name,int rows,int seats) throws SQLException;
    void addShow(int movie,int screen,LocalDateTime start,BigDecimal price) throws SQLException;
}
