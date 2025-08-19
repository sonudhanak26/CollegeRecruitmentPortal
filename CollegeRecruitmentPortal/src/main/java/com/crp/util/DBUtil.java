package com.crp.util;

import com.crp.config.AppContextListener;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    public static Connection getConnection() throws Exception {
        String url = AppContextListener.dbProps.getProperty("db.url");
        String user = AppContextListener.dbProps.getProperty("db.user");
        String pass = AppContextListener.dbProps.getProperty("db.password");
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }
}
