package com.example.repository;

import com.example.model.Series;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeriesRepository {

    //метод создает таблицу если ее нет
    private void initializeDatabase() {
        //Statement - интерфейс для выполнения SQL-запросов без параметров
        //Позволяет выполнять SELECT, INSERT, UPDATE, DELETE и другие запросы
        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS series (" +
                    "id SERIAL PRIMARY KEY, " +
                    "title TEXT NOT NULL, " +
                    "genre TEXT NOT NULL, " +
                    "seasons INTEGER, " +
                    "episodes INTEGER, " +
                    "year INTEGER, " +
                    "rating REAL)";
            //булеан метод, выполняет запросы
            statement.execute(sql);

            System.out.println("Таблица series создана (пустая)");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //метод чтобы получить все сериалы из базы
    public List<Series> getAllSeries() {
        initializeDatabase();
        List<Series> seriesList = new ArrayList<>();
        String sql = "SELECT * FROM series ORDER BY id";

        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {// Выполняем запрос и получаем результат

            while (resultSet.next()) {//пока есть следующая строка
                // Для каждой строки создаём объект Series
                Series series = new Series(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("genre"),
                        resultSet.getInt("seasons"),
                        resultSet.getInt("episodes"),
                        resultSet.getInt("year"),
                        resultSet.getDouble("rating")
                );
                seriesList.add(series);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return seriesList;// Возвращаем заполненный список
    }
    // Получить один сериал по ID
    public Series getSeriesById(int id) {
        initializeDatabase();
        String sql = "SELECT * FROM series WHERE id = ?";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);// Подставляем значение вместо первого ?

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {// Если нашли запись
                return new Series(// Создаём и возвращаем объект
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("genre"),
                        resultSet.getInt("seasons"),
                        resultSet.getInt("episodes"),
                        resultSet.getInt("year"),
                        resultSet.getDouble("rating")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;// Если не нашли - возвращаем null
    }
    // Добавить новый сериал
    public void addSeries(Series series) throws SQLException {
        initializeDatabase();
        // SQL-запрос для вставки (все ? будут заменены значениями)
        String sql = "INSERT INTO series (title, genre, seasons, episodes, year, rating) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            // Подставляем значения из объекта Series вместо placeholders
            statement.setString(1, series.getTitle());
            statement.setString(2, series.getGenre());
            statement.setInt(3, series.getSeasons());
            statement.setInt(4, series.getEpisodes());
            statement.setInt(5, series.getYear());
            statement.setDouble(6, series.getRating());

            statement.executeUpdate();// Выполняем запрос (INSERT, UPDATE, DELETE)
            System.out.println("Добавлен сериал: " + series.getTitle());
        }
    }

    // Обновить существующий сериал
    public void updateSeries(Series series) throws SQLException {
        initializeDatabase();
        String sql = "UPDATE series SET title = ?, genre = ?, seasons = ?, episodes = ?, year = ?, rating = ? WHERE id = ?";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, series.getTitle());
            statement.setString(2, series.getGenre());
            statement.setInt(3, series.getSeasons());
            statement.setInt(4, series.getEpisodes());
            statement.setInt(5, series.getYear());
            statement.setDouble(6, series.getRating());
            statement.setInt(7, series.getId());

            statement.executeUpdate();
            System.out.println("Обновлен сериал: " + series.getTitle());
        }
    }

    public void deleteSeries(int id) throws SQLException {
        initializeDatabase();
        String sql = "DELETE FROM series WHERE id = ?"; // SQL для удаления

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id); // Подставляем ID
            int rowsAffected = statement.executeUpdate(); // Выполняем удаление

            if (rowsAffected > 0) {
                System.out.println("Удален сериал с ID: " + id);
            } else {
                System.out.println("Сериал с ID " + id + " не найден");
            }
        }
    }
}