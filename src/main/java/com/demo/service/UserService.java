package com.demo.service;
import com.demo.model.User;
import java.sql.SQLException;
import java.util.List;
public interface UserService {
    User login(String email,String password) throws SQLException;
    void register(String name,String email,String contact,String password) throws SQLException;
    List<User> users() throws SQLException;
}
