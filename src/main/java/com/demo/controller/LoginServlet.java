package com.demo.controller;
import com.demo.exceptions.BookingException;
import com.demo.filter.AuthenticationFilter;
import com.demo.model.User;
import com.demo.service.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends BaseServlet {
    private final UserService users=new UserServiceImpl();
    private String home(User u){return "ADMIN".equals(u.getRole())?"/admin":"/user";}
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(user(req)!=null){redirect(req,resp,home(user(req)));return;}
        view(req,resp,"login");
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(user(req)!=null){redirect(req,resp,home(user(req)));return;}
        try {
            User u=users.login(req.getParameter("email"),req.getParameter("password"));
            req.changeSessionId();req.getSession().setAttribute("csrf",AuthenticationFilter.newToken());req.getSession().setAttribute("currentUser",u);
            flash(req,"Welcome, "+u.getName()+"!","success");redirect(req,resp,home(u));
        }catch(BookingException e){req.setAttribute("flash",e.getMessage());req.setAttribute("flashKind","error");view(req,resp,"login");}
        catch(SQLException e){fail(req,resp,e);}
    }
}
