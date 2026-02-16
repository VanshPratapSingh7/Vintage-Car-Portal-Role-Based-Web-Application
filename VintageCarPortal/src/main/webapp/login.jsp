<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>Login</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="card">

        <h2>Welcome Back</h2>
        <p class="subtitle">
            Step into the world of timeless vintage automobiles
        </p>

        <form action="LoginServlet" method="post">
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Login</button>
        </form>

        <p class="link-text">
            New here? <a href="register.jsp">Create an account</a>
        </p>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
