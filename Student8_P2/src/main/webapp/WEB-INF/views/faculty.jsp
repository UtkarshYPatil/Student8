<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Faculty Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Faculty Dashboard</h1>
    <div class="box">
        <p><b>User:</b> <c:out value="${sessionScope.username}"/> &nbsp; <b>Role:</b> <c:out value="${sessionScope.role}"/></p>
    </div>
    <div class="box">
        <ul>
            <li>View Students</li>
            <li>Enter Marks</li>
            <li>View Timetable</li>
        </ul>
    </div>
    <a class="button" href="${pageContext.request.contextPath}/logout">Logout</a>
</div>
</body>
</html>
