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

public class ShowOneSeriesServlet extends HttpServlet {

    private SeriesService seriesService = new SeriesService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Получаем параметр id из URL (например: showone?id=5)
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            response.getWriter().println("ID не указан");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            // Ищем сериал по ID
            Series series = seriesService.getSeriesById(id);

            if (series == null) {
                response.getWriter().println("Сериал не найден");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();

            out.println("<html>");
            out.println("<head><title>Редактирование</title></head>");
            out.println("<body>");
            out.println("<h1>Редактирование сериала</h1>");
            // Форма отправляет данные на URL 'add' методом POST
            out.println("<form method='post' action='add'>");
            // Скрытое поле с ID - нужно чтобы знать, какой сериал обновлять
            out.printf("<input type='hidden' name='id' value='%d'>", series.getId());
            // Поля формы, заполненные данными из найденного сериала
            out.println("Название: <input type='text' name='title' value='" + series.getTitle() + "'><br>");
            out.println("Жанр: <input type='text' name='genre' value='" + series.getGenre() + "'><br>");
            out.println("Сезоны: <input type='number' name='seasons' value='" + series.getSeasons() + "'><br>");
            out.println("Эпизоды: <input type='number' name='episodes' value='" + series.getEpisodes() + "'><br>");
            out.println("Год: <input type='number' name='year' value='" + series.getYear() + "'><br>");
            out.println("Рейтинг: <input type='number' step='0.1' name='rating' value='" + series.getRating() + "'><br>");
            out.println("<input type='submit' value='Сохранить'>");
            out.println("</form>");
            out.println("<a href='show'>Назад к списку</a>");
            out.println("</body></html>");

        } catch (NumberFormatException e) {
            response.getWriter().println("Неверный ID");
        }
    }
}