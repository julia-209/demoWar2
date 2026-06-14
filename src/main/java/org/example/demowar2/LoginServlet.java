package org.example.demowar2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private Map<String, String> userDatabase;

    @Override
    public void init() throws ServletException {
        userDatabase = new HashMap<>();
        userDatabase.put("admin", "admin123");
        userDatabase.put("user", "user123");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html><html><head><title>Вход</title></head><body>");
        out.println("<h2>Вход в систему</h2>");

        if ("true".equals(req.getParameter("error"))) {
            out.println("<p style='color: red;'><b>Ошибка:</b> Неверное имя пользователя или пароль!</p>");
        }

        out.println("<form method='POST' action='login'>");
        out.println("Имя пользователя: <input type='text' name='username' required><br><br>");
        out.println("Пароль: <input type='password' name='password' required><br><br>");
        out.println("<input type='submit' value='Войти'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (userDatabase.containsKey(username) && userDatabase.get(username).equals(password)) {

            // 1. СОЗДАЕМ COOKIE с именем пользователя и отправляем клиенту
            Cookie userCookie = new Cookie("username", username);
            userCookie.setMaxAge(3600); // Время жизни cookie: 1 час (в секундах)
            userCookie.setPath(req.getContextPath() + "/"); // Доступно для всего приложения
            resp.addCookie(userCookie); // Отправка cookie клиенту

            // 2. СОЗДАЕМ СЕССИЮ для пользователя
            HttpSession session = req.getSession();
            session.setAttribute("currentUser", username);

            // Перенаправляем на WelcomeServlet
            resp.sendRedirect(req.getContextPath() + "/welcome");
        } else {
            resp.sendRedirect(req.getContextPath() + "/login?error=true");
        }
    }
}
