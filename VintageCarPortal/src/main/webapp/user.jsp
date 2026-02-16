<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String role = (String) session.getAttribute("role");
    if (role == null || !role.equals("user")) {
        response.sendRedirect("login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>User Dashboard | Vintage Car Portal</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="dashboard">

        <h2>Welcome Explorer</h2>
        <p class="message">Discover, buy and sell timeless vintage cars</p>

        <a href="UserViewCarsServlet">🚗 View Vintage Cars</a>
        <a href="SellCarServlet">💰 Sell Your Car</a>
        <a href="LogoutServlet">🚪 Logout</a>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
