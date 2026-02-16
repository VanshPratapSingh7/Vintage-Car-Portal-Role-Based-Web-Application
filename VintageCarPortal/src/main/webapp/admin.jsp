<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String role = (String) session.getAttribute("role");
    if (role == null || !role.equals("admin")) {
        response.sendRedirect("login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>Admin Dashboard | Vintage Car Portal</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="dashboard">

        <h2>Admin Control Panel</h2>
        <p class="message">Manage vintage cars from around the world</p>

        <a href="addCar.jsp">➕ Add Vintage Car</a>
        <a href="ViewCarsServlet">📋 View All Cars</a>
        <a href="LogoutServlet">🚪 Logout</a>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
