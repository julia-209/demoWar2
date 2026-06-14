package org.example.demowar2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    // Имитация базы данных пользователей
    private static Map<String, String> users = new HashMap<>();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Перенаправляем на страницу регистрации
        resp.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // Проверяем, существует ли пользователь
        if (users.containsKey(username)) {
            // Пользователь уже существует
            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Ошибка</title></head><body>");
            out.println("<h2 style='color:red;'>Ошибка регистрации!</h2>");
            out.println("<p>Пользователь с именем '" + username + "' уже существует.</p>");
            out.println("<br><a href='register.html'>Попробовать другое имя</a>");
            out.println("<br><a href='login.html'>Войти в систему</a>");
            out.println("</body></html>");
        } else {
            // Регистрируем нового пользователя
            users.put(username, password);

            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Успех</title></head><body>");
            out.println("<h2 style='color:green;'>Регистрация успешна!</h2>");
            out.println("<p>Пользователь <b>" + username + "</b> зарегистрирован.</p>");
            out.println("<br><a href='login.html'>Войти в систему</a>");
            out.println("</body></html>");
        }
    }
}