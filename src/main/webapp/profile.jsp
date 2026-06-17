<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- 01. Проверка авторизации: если нет сессии, редирект на вход --%>
<c:if test="${empty sessionScope.currentUser}">
    <c:redirect url="login.html"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Профиль пользователя</title>
    <style>
        body { font-family: sans-serif; margin: 40px; }
        .info { background: #f0f0f0; padding: 15px; border-radius: 5px; }
        .logout-btn { background: #d9534f; color: white; padding: 10px 20px; border: none; cursor: pointer; }
    </style>
</head>
<body>
<h2>👤 Личный кабинет</h2>

<div class="info">
    <p><b>Пользователь:</b> <c:out value="${sessionScope.currentUser}"/></p>
    <p><b>ID сессии:</b> ${pageContext.session.id}</p>
    <p><b>Создана:</b> ${pageContext.session.creationTime}</p>

    <%-- 02. JSTL условный оператор --%>
    <c:if test="${sessionScope.currentUser == 'admin'}">
        <p style="color: red; font-weight: bold;">⚠️ Вы вошли как Администратор</p>
    </c:if>
    <c:if test="${sessionScope.currentUser != 'admin'}">
        <p style="color: green;">✅ Обычный пользователь</p>
    </c:if>
</div>

<br>
<%-- 03. Кнопка выхода (отправляет POST на /logout) --%>
<form action="logout" method="post">
    <button type="submit" class="logout-btn">🚪 Logout</button>
</form>

<br><a href="welcome">← На главную</a>
</body>
</html>