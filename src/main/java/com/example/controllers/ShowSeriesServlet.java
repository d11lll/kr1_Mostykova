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
import java.util.List;

public class ShowSeriesServlet extends HttpServlet {

    private SeriesService seriesService = new SeriesService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Series> list = seriesService.getAllSeries();

        response.setContentType("text/html;charset=UTF-8");//Говорит браузеру: "ожидай HTML с русскими символами"
        PrintWriter out = response.getWriter();//Создает "ручку" для записи HTML в ответ

        out.println("<html>");
        out.println("<head><title>Все сериалы</title></head>");
        out.println("<body>");
        out.println("<h1>Все сериалы</h1>");
        out.println("<a href='add'>Добавить сериал</a> | ");
        out.println("<a href='index'>На главную</a><br><br>");

        if (list.isEmpty()) {
            out.println("<p>Список сериалов пустой. <a href='add'>Добавьте первый сериал</a></p>");
        } else {
            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Название</th><th>Жанр</th><th>Сезоны</th><th>Эпизоды</th><th>Год</th><th>Рейтинг</th><th>Действие</th></tr>");

            // Для каждого сериала в списке создаём строку таблицы
            for (Series s : list) {
                out.printf("<tr><td>%d</td><td>%s</td><td>%s</td><td>%d</td><td>%d</td><td>%d</td><td>%.1f</td>" +
                                "<td>" +
                                "<a href='showone?id=%d'>Просмотр</a> | " +
                                "<a href='delete?id=%d' onclick='return confirm(\"Вы уверены, что хотите удалить сериал?\");'>Удалить</a>" +
                                "</td></tr>",
                        s.getId(), s.getTitle(), s.getGenre(), s.getSeasons(), s.getEpisodes(),
                        s.getYear(), s.getRating(), s.getId(), s.getId());
            }

            out.println("</table>");
        }
        out.println("</body></html>");
    }
}