package com.demo.filter;

import com.demo.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {
    private static final SecureRandom RANDOM=new SecureRandom();
    public static String newToken(){
        byte[] bytes=new byte[32];RANDOM.nextBytes(bytes);return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
    public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain) throws IOException,ServletException{
        HttpServletRequest req=(HttpServletRequest)request;
        HttpServletResponse resp=(HttpServletResponse)response;
        req.setCharacterEncoding("UTF-8");resp.setCharacterEncoding("UTF-8");
        resp.setHeader("X-Content-Type-Options","nosniff");resp.setHeader("X-Frame-Options","DENY");
        resp.setHeader("Referrer-Policy","same-origin");
        String path=req.getServletPath();
        if(path.startsWith("/css/")||path.startsWith("/js/")){chain.doFilter(req,resp);return;}
        resp.setHeader("Cache-Control","no-store");
        HttpSession session=req.getSession();
        if(session.getAttribute("csrf")==null)session.setAttribute("csrf",newToken());
        User user=(User)session.getAttribute("currentUser");
        if(path.equals("/user")||path.equals("/admin")||path.equals("/logout")||path.startsWith("/user/")||path.startsWith("/admin/")){
            if(user==null){resp.sendRedirect(req.getContextPath()+"/login");return;}
            if((path.startsWith("/admin")&&!"ADMIN".equals(user.getRole()))||(path.startsWith("/user")&&!"USER".equals(user.getRole()))){
                resp.sendError(403,"You do not have permission to access this page.");return;
            }
        }
        if("POST".equalsIgnoreCase(req.getMethod())&&!session.getAttribute("csrf").equals(req.getParameter("csrf"))){
            resp.sendError(403,"Invalid or expired form token. Refresh the page and try again.");return;
        }
        Object flash=session.getAttribute("flash"), kind=session.getAttribute("flashKind");
        if(flash!=null){req.setAttribute("flash",flash);req.setAttribute("flashKind",kind);session.removeAttribute("flash");session.removeAttribute("flashKind");}
        chain.doFilter(req,resp);
    }
}
