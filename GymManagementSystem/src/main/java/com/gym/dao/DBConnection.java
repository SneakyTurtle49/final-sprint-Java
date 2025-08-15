package com.gym.dao;

import com.gym.utils.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DBConnection {
    private static String url;
    private static String user;
    private static String password;

    static {
        loadProps();
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            Logger.error("PostgreSQL Driver not found.", e);
        }
    }

    private static void loadProps() {
        Properties props = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in != null) {
                props.load(in);
                url = props.getProperty("db.url");
                user = props.getProperty("db.user");
                password = props.getProperty("db.password");
                String logFile = props.getProperty("log.file");
                com.gym.utils.Logger.setFilePath(logFile);
            } else {
                Logger.warn("application.properties not found; using defaults");
                url = "jdbc:postgresql://localhost:5432/gymdb";
                user = "postgres";
                password = "postgres";
            }
        } catch (IOException e) {
            Logger.error("Failed to load DB properties.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
