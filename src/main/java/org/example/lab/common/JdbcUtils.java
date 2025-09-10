package org.example.lab.common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Общие утилиты для работы с JDBC подключением
 */
public final class JdbcUtils {
    private static final String URL = "jdbc:mysql://localhost:3306/lab_assignments?useSSL=false&serverTimezone=UTC&useUnicode=true&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASS = "root"; // пароль root как указал пользователь

    private JdbcUtils() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
