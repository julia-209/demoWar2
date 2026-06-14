package org.example.demowar2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // Читаем Cookie
        String usernameFromCookie = "Неизвестный пользователь";
        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("username".equals(cookie.getName())) {
                    usernameFromCookie = cookie.getValue();
                    break;
                }
            }
        }

        out.println("<!DOCTYPE html><html><head><title>Добро пожаловать</title></head><body>");

        // Отображаем имя, полученное ИЗ COOKIE
        out.println("<h2>Привет, " + usernameFromCookie + "! (Данные из Cookie)</h2>");
        out.println("<p>Ваш браузер отправил нам cookie с вашим именем.</p>");

        out.println("<br>");
        out.println("<a href='" + req.getContextPath() + "/userinfo'>");
        out.println("<button style='padding: 10px 20px; font-size: 16px;'>Посмотреть данные из Сессии (Session)</button>");
        out.println("</a>");

        out.println("<br><br><a href='" + req.getContextPath() + "/logout'>Выйти из системы</a>");
        out.println("</body></html>");
    }
}