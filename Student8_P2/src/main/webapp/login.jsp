<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Portal Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Student &amp; Faculty Portal</h1>
    <c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
    <form class="box" action="login" method="post">
        <label>Username <input type="text" name="username" required></label>
        <label>Password <input type="password" name="password" required></label>
        <button type="submit">Login</button>
    </form>
    <p>Demo users: admin/admin123, student/student123, faculty/faculty123</p>
</div>
</body>
</html>
