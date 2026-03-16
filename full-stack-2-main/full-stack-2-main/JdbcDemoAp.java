package com.klef.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcDemoAp {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/fullstack?useSSL=false&serverTimezone=UTC";
        String user = "jdbcuser";
        String pass = "kavya@04"

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(url, user, pass)) {
                System.out.println("Connected successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}