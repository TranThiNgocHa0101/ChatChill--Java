package com.chatchill;

import java.sql.Connection;
import java.sql.DriverManager;

public class database {
    public static Connection connectionDb() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost/chatchill", "root", "");
        }catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}
