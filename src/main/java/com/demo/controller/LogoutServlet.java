package com.demo.controller;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/logout")
public class LogoutServlet extends BaseServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws IOException{redirect(req,resp,"/login");}
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException{
        req.getSession().invalidate();redirect(req,resp,"/login");
    }
}
