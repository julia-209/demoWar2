package org.example.demowar2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet("/userinfo")
public class UserInfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // Получаем сессию (false означает: не создавать новую, если её нет)
        HttpSession session = req.getSession(false);

        // Защита: если сессии нет или в ней нет пользователя, кидаем на логин
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Получаем имя пользователя ИМЕННО ИЗ СЕССИИ
        String usernameFromSession = (String) session.getAttribute("currentUser");

        out.println("<!DOCTYPE html><html><head><title>Информация о сессии</title></head><body>");
        out.println("<h2>Информация о пользователе (Данные из Session 🗄️)</h2>");
        out.println("<ul style='line-height: 1.8;'>");
        out.println("<li><b>Имя пользователя (из сессии):</b> " + usernameFromSession + "</li>");
        out.println("<li><b>ID сессии:</b> " + session.getId() + "</li>");
        out.println("<li><b>Время создания сессии:</b> " + new Date(session.getCreationTime()) + "</li>");
        out.println("<li><b>Последняя активность:</b> " + new Date(session.getLastAccessedTime()) + "</li>");
        out.println("<li><b>Таймаут сессии:</b> " + session.getMaxInactiveInterval() + " сек.</li>");
        out.println("</ul>");

        out.println("<br><a href='" + req.getContextPath() + "/welcome'>← Назад к приветствию</a>");
        out.println("</body></html>");
    }
}
