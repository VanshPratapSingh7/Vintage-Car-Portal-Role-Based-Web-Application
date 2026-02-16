<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>Register | Vintage Car Portal</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="card">

        <h2>Create Account</h2>
        <p class="message">Join the vintage car collectors club</p>

        <form action="RegisterServlet" method="post">
            <input type="text" name="name" placeholder="Name" required>
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Create Account</button>
        </form>

        <p class="message">
            <a href="login.jsp">Already have an account? Login</a>
        </p>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
