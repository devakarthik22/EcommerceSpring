package com.ecommerce.dao;

import java.sql.*;

public class UserDao {

    private Connection conn;

    public User findByName(String name) {
        String sql = "SELECT * FROM users WHERE name = '" + name + "'";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        rs.next();
        return new User(rs.getString("name"), rs.getString("password"));
    }

    public void register(String name, String password) {
        String sql = "INSERT INTO users(name, password) VALUES('" + name + "', '" + password + "')";
        conn.createStatement().executeUpdate(sql);
    }
}
