package com.demo.controller;
import com.demo.exceptions.BookingException;
import com.demo.service.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/admin/*")
public class AdminServlet extends BaseServlet {
    private final CatalogService catalog=new CatalogServiceImpl();
    private final BookingService booking=new BookingServiceImpl();
    private final UserService users=new UserServiceImpl();
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        try {
            switch(action(req)){
                case "/": case "/dashboard":
                    req.setAttribute("stats",booking.statistics());view(req,resp,"admin-dashboard");break;
                case "/movies":
                    req.setAttribute("movies",catalog.movies(true));
                    if(req.getParameter("edit")!=null)req.setAttribute("edit",catalog.movie(Input.id(req.getParameter("edit")),true));
                    view(req,resp,"admin-movies");break;
                case "/theaters":
                    List<Map<String,Object>> theaters=catalog.theaters();req.setAttribute("theaters",theaters);
                    if(req.getParameter("edit")!=null){
                        int id=Input.id(req.getParameter("edit"));req.setAttribute("edit",theaters.stream().filter(t->((Number)t.get("id")).intValue()==id).findFirst().orElseThrow(()->new BookingException("Theater not found.")));
                    }
                    view(req,resp,"admin-theaters");break;
                case "/screens":
                    req.setAttribute("theaters",catalog.theaters());req.setAttribute("screens",catalog.screens());view(req,resp,"admin-screens");break;
                case "/shows":
                    req.setAttribute("movies",catalog.movies(false));req.setAttribute("screens",catalog.screens());
                    req.setAttribute("shows",catalog.shows(null,null,false));view(req,resp,"admin-shows");break;
                case "/users":
                    req.setAttribute("users",users.users());view(req,resp,"admin-users");break;
                case "/bookings":
                    Integer uid=req.getParameter("user")==null?null:Input.id(req.getParameter("user"));
                    req.setAttribute("bookings",booking.bookings(uid));view(req,resp,"admin-bookings");break;
                case "/reviews":
                    req.setAttribute("reviews",booking.reviews());view(req,resp,"admin-reviews");break;
                default:resp.sendError(404);
            }
        }catch(BookingException e){flash(req,e.getMessage(),"error");redirect(req,resp,"/admin");}
        catch(SQLException e){fail(req,resp,e);}
    }
    private String p(HttpServletRequest req,String key){return req.getParameter(key);}
    private int editId(HttpServletRequest req){String id=p(req,"id");return id==null||id.isBlank()||"0".equals(id)?0:Input.id(id);}
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        String target="/admin",message="Saved successfully.";
        try{
            switch(action(req)){
                case "/movie-save":
                    target="/admin/movies";int mid=editId(req);
                    if(mid>0)target+="?edit="+mid;
                    catalog.saveMovie(mid,p(req,"title"),p(req,"genre"),p(req,"language"),p(req,"duration"),p(req,"description"),p(req,"poster"));
                    target="/admin/movies";break;
                case "/movie-active":
                    target="/admin/movies";catalog.movieActive(Input.id(p(req,"id")),"true".equals(p(req,"active")));message="Movie visibility updated.";break;
                case "/theater-save":
                    target="/admin/theaters";int tid=editId(req);
                    if(tid>0)target+="?edit="+tid;
                    catalog.saveTheater(tid,p(req,"name"),p(req,"location"));target="/admin/theaters";break;
                case "/theater-active":
                    target="/admin/theaters";catalog.theaterActive(Input.id(p(req,"id")),"true".equals(p(req,"active")));message="Theater visibility updated.";break;
                case "/screen-add":
                    target="/admin/screens";catalog.addScreen(p(req,"theater"),p(req,"name"),p(req,"rows"),p(req,"seats"));break;
                case "/show-add":
                    target="/admin/shows";catalog.addShow(p(req,"movie"),p(req,"screen"),p(req,"start"),p(req,"price"));message="Show scheduled successfully.";break;
                case "/review-status":
                    target="/admin/reviews";booking.moderate(Input.id(p(req,"id")),p(req,"status"));message="Review status updated.";break;
                default:resp.sendError(404);return;
            }
            flash(req,message,"success");redirect(req,resp,target);
        }catch(BookingException e){flash(req,e.getMessage(),"error");redirect(req,resp,target);}
        catch(SQLException e){fail(req,resp,e);}
    }
}
