package com.example.controllers;

import com.example.model.Series;
import com.example.services.SeriesService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class AddSeriesServlet extends HttpServlet {

    private SeriesService seriesService = new SeriesService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Добавление</title></head>");
        out.println("<body>");
        out.println("<h1>Добавление сериала</h1>");
        out.println("<form method='post' action='add'>");
        out.println("Название: <input type='text' name='title'><br>");
        out.println("Жанр: <input type='text' name='genre'><br>");
        out.println("Сезоны: <input type='number' name='seasons'><br>");
        out.println("Эпизоды: <input type='number' name='episodes'><br>");
        out.println("Год: <input type='number' name='year'><br>");
        out.println("Рейтинг: <input type='number' step='0.1' name='rating'><br>");
        out.println("<input type='submit' value='Добавить'>");
        out.println("</form>");
        out.println("<a href='show'>Назад к списку</a>");
        out.println("</body></html>");
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        try {
            Series series = new Series();

            if (idParam != null && !idParam.isEmpty()) {
                series.setId(Integer.parseInt(idParam));
            }

            series.setTitle(request.getParameter("title"));
            series.setGenre(request.getParameter("genre"));
            series.setSeasons(Integer.parseInt(request.getParameter("seasons")));
            series.setEpisodes(Integer.parseInt(request.getParameter("episodes")));
            series.setYear(Integer.parseInt(request.getParameter("year")));
            series.setRating(Double.parseDouble(request.getParameter("rating")));

            if (series.getId() == 0) {
                seriesService.addSeries(series);
            } else {
                seriesService.updateSeries(series);
            }

            response.sendRedirect("show");

        } catch (Exception e) {
            response.getWriter().println("Ошибка: " + e.getMessage());
        }
    }
}