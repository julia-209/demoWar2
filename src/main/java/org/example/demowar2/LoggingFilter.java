package org.example.demowar2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebFilter("/*") // Ловим все запросы
public class LoggingFilter implements Filter {
    private static final String LOG_DIR = "/WEB-INF/logs/";
    private static final String LOG_FILE = "access.log";
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        String ip = req.getRemoteAddr();
        String url = req.getRequestURI();
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logMsg = time + " | IP: " + ip + " | URL: " + url + "\n";

        // Запись в файл
        String filePath = req.getServletContext().getRealPath(LOG_DIR + LOG_FILE);
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {
            writer.println(logMsg);
        } catch (Exception e) {
            System.err.println("Ошибка записи в лог: " + e.getMessage());
        }

        // Пропускаем запрос дальше
        chain.doFilter(request, response);
    }
}