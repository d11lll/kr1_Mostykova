package com.example.listeners;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DbContextListener implements ServletContextListener {

    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Приложение запущено");
    }

    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Приложение остановлено");
    }
}