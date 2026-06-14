package org.example.demowar2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 1. Уничтожаем сессию на сервере
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // 2. Удаляем Cookie на клиенте (устанавливаем MaxAge в 0)
        Cookie cookie = new Cookie("username", "");
        cookie.setMaxAge(0);
        cookie.setPath(req.getContextPath() + "/");
        resp.addCookie(cookie);

        resp.sendRedirect(req.getContextPath() + "/login");
    }
}

