package com.example.repository;

import com.example.model.Series;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeriesRepository {

    private void initializeDatabase() {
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
            statement.execute(sql);

            System.out.println("Таблица series создана (пустая)");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Series> getAllSeries() {
        initializeDatabase(); // ДОБАВИТЬ ЭТУ СТРОЧКУ
        List<Series> seriesList = new ArrayList<>();
        String sql = "SELECT * FROM series ORDER BY id";

        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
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
        return seriesList;
    }

    public Series getSeriesById(int id) {
        initializeDatabase(); // ДОБАВИТЬ ЭТУ СТРОЧКУ
        String sql = "SELECT * FROM series WHERE id = ?";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new Series(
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
        return null;
    }

    public void addSeries(Series series) throws SQLException {
        initializeDatabase(); // ДОБАВИТЬ ЭТУ СТРОЧКУ
        String sql = "INSERT INTO series (title, genre, seasons, episodes, year, rating) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, series.getTitle());
            statement.setString(2, series.getGenre());
            statement.setInt(3, series.getSeasons());
            statement.setInt(4, series.getEpisodes());
            statement.setInt(5, series.getYear());
            statement.setDouble(6, series.getRating());

            statement.executeUpdate();
            System.out.println("Добавлен сериал: " + series.getTitle());
        }
    }

    public void updateSeries(Series series) throws SQLException {
        initializeDatabase(); // ДОБАВИТЬ ЭТУ СТРОЧКУ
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
}