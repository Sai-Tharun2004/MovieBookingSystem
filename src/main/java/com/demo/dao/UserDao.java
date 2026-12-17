package com.demo.dao;

import com.demo.model.User;
import java.sql.SQLException;
import java.util.List;

public interface UserDao {
    User authenticate(String email, String password) throws SQLException;
    void register(String name, String email, String contact, String password) throws SQLException;
    List<User> findUsers() throws SQLException;
}
