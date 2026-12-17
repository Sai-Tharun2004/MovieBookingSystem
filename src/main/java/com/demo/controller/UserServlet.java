package com.demo.controller;
import com.demo.exceptions.BookingException;
import com.demo.service.*;
import com.demo.model.Movie;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/user/*")
public class UserServlet extends BaseServlet {
    private final CatalogService catalog=new CatalogServiceImpl();
    private final BookingService booking=new BookingServiceImpl();
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        try {
            switch(action(req)){
                case "/": case "/movies":
                    List<Movie> movies=catalog.movies(false);
                    String search=req.getParameter("q");
                    if(search!=null&&!search.isBlank()){String q=search.trim().toLowerCase(Locale.ROOT);movies.removeIf(m->!(m.getTitle()+" "+m.getLanguage()+" "+m.getGenre()).toLowerCase(Locale.ROOT).contains(q));}
                    req.setAttribute("movies",movies);view(req,resp,"movies");break;
                case "/movie":
                    int movie=Input.id(req.getParameter("id"));req.setAttribute("movie",catalog.movie(movie,false));
                    req.setAttribute("theaters",catalog.theatersForMovie(movie));req.setAttribute("reviews",catalog.approvedReviews(movie));
                    view(req,resp,"movie");break;
                case "/shows":
                    int mid=Input.id(req.getParameter("movie")), tid=Input.id(req.getParameter("theater"));
                    req.setAttribute("movie",catalog.movie(mid,false));req.setAttribute("shows",catalog.shows(mid,tid,true));view(req,resp,"shows");break;
                case "/seats":
                    int sid=Input.id(req.getParameter("show"));Map<String,Object> show=catalog.show(sid);
                    if(!Boolean.TRUE.equals(show.get("upcoming"))||!Boolean.TRUE.equals(show.get("movie_active"))||!Boolean.TRUE.equals(show.get("theater_active")))throw new BookingException("This show is no longer available.");
                    req.setAttribute("show",show);req.setAttribute("layout",booking.layout(sid,show));view(req,resp,"seats");break;
                case "/bookings":
                    req.setAttribute("bookings",booking.bookings(user(req).getId()));view(req,resp,"bookings");break;
                case "/ticket":
                    req.setAttribute("booking",booking.booking(Input.id(req.getParameter("id")),user(req).getId()));view(req,resp,"ticket");break;
                case "/review":
                    Map<String,Object> b=booking.booking(Input.id(req.getParameter("id")),user(req).getId());
                    if(!Boolean.TRUE.equals(b.get("reviewable")))throw new BookingException("You may review only once, after your confirmed show has ended.");
                    req.setAttribute("booking",b);view(req,resp,"review");break;
                default:resp.sendError(404);
            }
        }catch(BookingException e){flash(req,e.getMessage(),"error");redirect(req,resp,"/user/movies");}
        catch(SQLException e){fail(req,resp,e);}
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        String fallback="/user/bookings";
        try{
            int uid=user(req).getId();
            switch(action(req)){
                case "/book":
                    int show=Input.id(req.getParameter("show"));fallback="/user/seats?show="+show;
                    if(!"yes".equals(req.getParameter("payment")))throw new BookingException("Confirm the simulated payment.");
                    int id=booking.book(uid,show,req.getParameterValues("seats"));
                    flash(req,"Booking confirmed! Your seats are reserved.","success");redirect(req,resp,"/user/ticket?id="+id);break;
                case "/cancel":
                    booking.cancel(uid,Input.id(req.getParameter("id")));flash(req,"Booking cancelled. Seats released; simulated payment reversed.","success");redirect(req,resp,"/user/bookings");break;
                case "/review":
                    int bid=Input.id(req.getParameter("id"));fallback="/user/review?id="+bid;
                    booking.review(uid,bid,req.getParameter("rating"),req.getParameter("comment"));
                    flash(req,"Your review was submitted for admin approval.","success");redirect(req,resp,"/user/bookings");break;
                default:resp.sendError(404);
            }
        }catch(BookingException e){flash(req,e.getMessage(),"error");redirect(req,resp,fallback);}
        catch(SQLException e){fail(req,resp,e);}
    }
}
