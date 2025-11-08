package com.example.services;

import com.example.model.Series;
import com.example.repository.SeriesRepository;

import java.sql.SQLException;
import java.util.List;

public class SeriesService {

    private SeriesRepository seriesRepository = new SeriesRepository();

    public List<Series> getAllSeries() {
        return seriesRepository.getAllSeries();
    }

    public Series getSeriesById(int id) {
        return seriesRepository.getSeriesById(id);
    }

    public void addSeries(Series series) {
        try {
            seriesRepository.addSeries(series);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка добавления сериала", e);
        }
    }

    public void updateSeries(Series series) {
        try {
            seriesRepository.updateSeries(series);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка обновления сериала", e);
        }
    }

    public void deleteSeries(int id) {
        try {
            seriesRepository.deleteSeries(id);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления сериала", e);
        }
    }
}