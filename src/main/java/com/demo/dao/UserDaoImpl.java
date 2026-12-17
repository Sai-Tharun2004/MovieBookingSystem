package com.demo.dao;

import com.demo.model.User;
import com.demo.util.DBConnection;
import com.demo.util.PasswordUtil;
import java.sql.*;
import java.util.*;

public class UserDaoImpl implements UserDao {
    private User map(ResultSet rs) throws SQLException {
        return new User(rs.getInt("id"),rs.getString("name"),rs.getString("email"),rs.getString("contact"),rs.getString("role"));
    }
    public User authenticate(String email,String password) throws SQLException {
        try(Connection c=DBConnection.getConnection();
            PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE email=?")) {
            p.setString(1,email);
            try(ResultSet rs=p.executeQuery()) {
                return rs.next() && PasswordUtil.verify(password,rs.getString("password_hash")) ? map(rs) : null;
            }
        }
    }
    public void register(String name,String email,String contact,String password) throws SQLException {
        try(Connection c=DBConnection.getConnection();
            PreparedStatement p=c.prepareStatement("INSERT INTO users(name,email,contact,password_hash,role) VALUES(?,?,?,?,'USER')")) {
            p.setString(1,name); p.setString(2,email); p.setString(3,contact); p.setString(4,PasswordUtil.hash(password)); p.executeUpdate();
        }
    }
    public List<User> findUsers() throws SQLException {
        List<User> users=new ArrayList<>();
        try(Connection c=DBConnection.getConnection();
            PreparedStatement p=c.prepareStatement("SELECT id,name,email,contact,role FROM users WHERE role='USER' ORDER BY id DESC");
            ResultSet rs=p.executeQuery()) {
            while(rs.next()) users.add(map(rs));
        }
        return users;
    }
}
