package com.demo.controller;

import com.demo.model.User;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public abstract class BaseServlet extends HttpServlet {
    protected void view(HttpServletRequest req,HttpServletResponse resp,String page) throws ServletException,IOException{
        req.getRequestDispatcher("/WEB-INF/views/"+page+".jsp").forward(req,resp);
    }
    protected void redirect(HttpServletRequest req,HttpServletResponse resp,String path) throws IOException{
        resp.sendRedirect(req.getContextPath()+path);
    }
    protected User user(HttpServletRequest req){return (User)req.getSession().getAttribute("currentUser");}
    protected String action(HttpServletRequest req){return req.getPathInfo()==null?"/":req.getPathInfo();}
    protected void flash(HttpServletRequest req,String message,String kind){req.getSession().setAttribute("flash",message);req.getSession().setAttribute("flashKind",kind);}
    protected void fail(HttpServletRequest req,HttpServletResponse resp,Exception e) throws ServletException,IOException{
        log("Movie Booking System request failed",e);resp.setStatus(500);req.setAttribute("message","The request could not be completed. Check the database connection and server log, then try again.");view(req,resp,"error");
    }
}
