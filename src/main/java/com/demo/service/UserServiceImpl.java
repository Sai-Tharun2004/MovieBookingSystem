package com.demo.service;
import com.demo.dao.*;
import com.demo.exceptions.BookingException;
import com.demo.model.User;
import java.sql.SQLException;
import java.util.*;
public class UserServiceImpl implements UserService {
    private final UserDao dao=new UserDaoImpl();
    public User login(String email,String password) throws SQLException {
        User user=dao.authenticate(email==null?"":email.trim().toLowerCase(Locale.ROOT),password);
        if(user==null) throw new BookingException("Invalid email or password.");
        return user;
    }
    public void register(String name,String email,String contact,String password) throws SQLException {
        name=Input.text(name,100,"Name"); email=Input.text(email,120,"Email").toLowerCase(Locale.ROOT);
        if(!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new BookingException("Enter a valid email.");
        if(contact==null || !contact.matches("[0-9]{10}")) throw new BookingException("Enter a 10-digit contact number.");
        if(password==null || password.length()<8 || password.length()>128) throw new BookingException("Password must be 8–128 characters.");
        try { dao.register(name,email,contact,password); }
        catch(SQLException e) { if(e.getErrorCode()==1062) throw new BookingException("This email is already registered."); throw e; }
    }
    public List<User> users() throws SQLException { return dao.findUsers(); }
}
