package org.example.demowar2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 1. Удаляем атрибут из сессии (триггерит HttpSessionAttributeListener)
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.removeAttribute("currentUser");
            session.invalidate();
        }

        // 2. Удаляем Cookie с клиента
        Cookie cookie = new Cookie("username", "");
        cookie.setMaxAge(0);
        cookie.setPath(req.getContextPath() + "/");
        resp.addCookie(cookie);

        // 3. Редирект на страницу входа
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }

    // Разрешаем вызов и через GET (для ссылки <a href="logout">)
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        doPost(req, resp);
    }
}

