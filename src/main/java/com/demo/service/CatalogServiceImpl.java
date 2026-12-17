package com.demo.service;
import com.demo.dao.*;
import com.demo.exceptions.BookingException;
import com.demo.model.Movie;
import java.sql.SQLException;
import java.net.URI;
import java.util.*;
public class CatalogServiceImpl implements CatalogService {
    private final CatalogDao dao=new CatalogDaoImpl();
    public List<Movie> movies(boolean admin) throws SQLException {return dao.movies(admin);}
    public Movie movie(int id,boolean admin) throws SQLException {Movie m=dao.movie(id,admin);if(m==null)throw new BookingException("Movie not found.");return m;}
    public List<Map<String,Object>> theatersForMovie(int id) throws SQLException {return dao.theatersForMovie(id);}
    public List<Map<String,Object>> theaters() throws SQLException {return dao.theaters();}
    public List<Map<String,Object>> screens() throws SQLException {return dao.screens();}
    public List<Map<String,Object>> shows(Integer movie,Integer theater,boolean future) throws SQLException {return dao.shows(movie,theater,future);}
    public Map<String,Object> show(int id) throws SQLException {Map<String,Object> sh=dao.show(id);if(sh==null)throw new BookingException("Show not found.");return sh;}
    public List<Map<String,Object>> approvedReviews(int movie) throws SQLException {return dao.approvedReviews(movie);}
    public void saveMovie(int id,String title,String genre,String language,String duration,String description,String poster) throws SQLException {
        poster=poster==null?"":poster.trim();
        if(!poster.isEmpty()){
            try {URI uri=URI.create(poster);if(!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost()==null || poster.length()>1000)throw new IllegalArgumentException();}
            catch(IllegalArgumentException e){throw new BookingException("Poster must be a valid HTTPS image URL (or blank).");}
        }
        dao.saveMovie(id,Input.text(title,150,"Title"),Input.text(genre,60,"Genre"),Input.text(language,40,"Language"),Input.number(duration,1,600,"Duration"),Input.text(description,2000,"Description"),poster);
    }
    public void movieActive(int id,boolean active) throws SQLException {dao.setMovieActive(id,active);}
    public void saveTheater(int id,String name,String location) throws SQLException {dao.saveTheater(id,Input.text(name,120,"Theater name"),Input.text(location,150,"Location"));}
    public void theaterActive(int id,boolean active) throws SQLException {dao.setTheaterActive(id,active);}
    public void addScreen(String theater,String name,String rows,String seats) throws SQLException {
        try{dao.addScreen(Input.id(theater),Input.text(name,60,"Screen name"),Input.number(rows,1,12,"Rows"),Input.number(seats,1,20,"Seats per row"));}
        catch(SQLException e){if(e.getErrorCode()==1062)throw new BookingException("That screen name already exists in this theater.");throw e;}
    }
    public void addShow(String movie,String screen,String start,String price) throws SQLException {dao.addShow(Input.id(movie),Input.id(screen),Input.date(start),Input.price(price));}
}
