package com.crp.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.InputStream;
import java.util.Properties;

@WebListener
public class AppContextListener implements ServletContextListener {
    public static Properties dbProps;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            String path = sce.getServletContext().getInitParameter("dbConfigLocation");
            InputStream is = sce.getServletContext().getResourceAsStream(path);
            dbProps = new Properties();
            dbProps.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB properties", e);
        }
    }
}
