package com.example.controllers;

import com.example.services.SeriesService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class DeleteSeriesServlet extends HttpServlet {

    private SeriesService seriesService = new SeriesService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Получаем ID из параметра URL
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            response.getWriter().println("ID не указан");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);

            // Удаляем сериал
            seriesService.deleteSeries(id);

            // Перенаправляем обратно на список сериалов
            response.sendRedirect("show");

        } catch (NumberFormatException e) {
            response.getWriter().println("Неверный ID");
        } catch (Exception e) {
            response.getWriter().println("Ошибка при удалении: " + e.getMessage());
        }
    }
}