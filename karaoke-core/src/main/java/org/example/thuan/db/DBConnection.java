package org.example.thuan.db;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
//TODO khong xu ly connection trong thu vien. day xuong web app.
public class DBConnection {
    private static String url;
    private static String user;
    private static String password;

    //TODO khong su dung khoi static
    static {
        Properties props = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new RuntimeException("Không tìm thấy file db.properties");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Không đọc được file db.properties", e);
        }
        url = props.getProperty("db.url");
        user = props.getProperty("db.user");
        password = props.getProperty("db.password");
    }

    //TODO su dung connection pool. su dung thu vien hikari
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
