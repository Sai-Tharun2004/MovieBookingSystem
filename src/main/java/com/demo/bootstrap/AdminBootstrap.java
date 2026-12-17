package com.demo.bootstrap;
import com.demo.util.*;
import java.sql.*;

public class AdminBootstrap {
    public static void main(String[] args) throws SQLException {
        String email="admin@portal.com", password="Admin@123";
        try(Connection c=DBConnection.getConnection();
            PreparedStatement check=c.prepareStatement("SELECT role,password_hash FROM users WHERE email=?")) {
            check.setString(1,email);
            try(ResultSet rs=check.executeQuery()){
                if(rs.next()){
                    if("ADMIN".equals(rs.getString("role")) && PasswordUtil.verify(password,rs.getString("password_hash")))
                        System.out.println("Demo admin already exists: "+email);
                    else System.out.println("Account already exists. No password or role changed.");
                    return;
                }
            }
            try(PreparedStatement p=c.prepareStatement("INSERT INTO users(name,email,contact,password_hash,role) VALUES(?,?,?,?,'ADMIN')")){
                p.setString(1,"Cinema Admin"); p.setString(2,email); p.setString(3,"9999999999"); p.setString(4,PasswordUtil.hash(password));
                p.executeUpdate(); System.out.println("Demo admin created. Email: "+email+" | Password: "+password);
            }
        }
    }
}
