package com.demo.controller;
import com.demo.exceptions.BookingException;
import com.demo.service.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

@WebServlet("/register")
public class RegisterServlet extends BaseServlet {
    private final UserService users=new UserServiceImpl();
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(user(req)!=null){redirect(req,resp,"/login");return;}view(req,resp,"register");
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(user(req)!=null){redirect(req,resp,"/login");return;}
        try {
            if(!Objects.equals(req.getParameter("password"),req.getParameter("confirm")))throw new BookingException("Passwords do not match.");
            users.register(req.getParameter("name"),req.getParameter("email"),req.getParameter("contact"),req.getParameter("password"));
            flash(req,"Account created. You can now sign in.","success");redirect(req,resp,"/login");
        }catch(BookingException e){req.setAttribute("flash",e.getMessage());req.setAttribute("flashKind","error");view(req,resp,"register");}
        catch(SQLException e){fail(req,resp,e);}
    }
}
