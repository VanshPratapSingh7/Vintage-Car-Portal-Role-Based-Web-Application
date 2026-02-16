<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>Sell Your Vintage Car</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="card">

        <h2>Sell Your Vintage Car</h2>
        <p class="message">List your classic car for vintage lovers</p>

        <form action="SellCarSubmitServlet" method="post">

            <label>Car Name</label>
            <input type="text" name="car_name" required>

            <label>Brand</label>
            <input type="text" name="brand" required>

            <label>Year</label>
            <input type="text" name="year" required>

            <label>Country</label>
            <input type="text" name="country" required>

            <label>Price</label>
            <input type="number" name="price" required>

            <button type="submit">Sell Car</button>

        </form>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
