package com.todoapp;

import java.sql.Connection;
import java.sql.DriverManager;

import static java.lang.Class.forName;

public class GenerateConnection {
    static Connection con;
    public static Connection createConnection() {
        String url = "jdbc:mysql://localhost:3306/tasks_db";
        String user = "root";
        String password = "root(your_password)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
