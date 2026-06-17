package org.example.demowar2;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebListener
public class UserActivityListener implements HttpSessionListener,
        HttpSessionAttributeListener, ServletContextListener {

    private String logFilePath;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Получаем реальный путь к приложению
        String appPath = sce.getServletContext().getRealPath("/");

        // Формируем путь к лог-файлу
        logFilePath = appPath + "WEB-INF" + File.separator +
                "logs" + File.separator + "session.log";

        // Создаём папку logs
        File logFile = new File(logFilePath);
        logFile.getParentFile().mkdirs();

        System.out.println("✅ UserActivityListener инициализирован");
        System.out.println("📂 Лог-файл: " + logFilePath);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("❌ UserActivityListener уничтожен");
    }

    private void log(String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logMsg = time + " | [SESSION] " + message + "\n";
        System.out.println(logMsg.trim());

        // ✅ Используем logFilePath
        if (logFilePath == null) {
            System.err.println("⚠️ logFilePath не инициализирован!");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(logFilePath, true))) {
            writer.println(logMsg);
        } catch (Exception e) {
            System.err.println("❌ Ошибка записи в лог: " + e.getMessage());
        }
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        log("🟢 Сессия создана: " + se.getSession().getId());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        String user = (String) session.getAttribute("currentUser");
        log("🔴 Сессия уничтожена: " + session.getId() +
                (user != null ? " (User: " + user + ")" : ""));
    }

    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        if ("currentUser".equals(event.getName())) {
            log("🔑 Вход в систему: " + event.getValue());
        }
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        if ("currentUser".equals(event.getName())) {
            log("🚪 Выход из системы: " + event.getValue());
        }
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {}
}