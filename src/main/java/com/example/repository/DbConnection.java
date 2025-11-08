package com.example.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    // Данные для подключения к базе данных
    private static final String URL = "jdbc:postgresql://localhost:5432/series_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    // статик - выполняется при первой загрузке класса
    static {
        try {
            // Загружаем драйвер PostgreSQL в память
            Class.forName("org.postgresql.Driver");
            System.out.println("PostgreSQL driver loaded successfully");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL driver not found", e);
        }
    }

    // Метод, который возвращает соединение с базой данных
    public static Connection getConnection() throws SQLException {
        // Создаём и возвращаем новое соединение
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}