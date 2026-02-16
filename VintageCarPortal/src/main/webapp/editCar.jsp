<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Car | Vintage Car Portal</title>

<!-- ✅ CSS LINK (VERY IMPORTANT) -->
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<%@ include file="header.jsp" %>

<!-- CENTER CONTENT -->
<div class="container">
    <div class="card">

        <h2>Edit Vintage Car</h2>

        <form action="UpdateCarServlet" method="post">

            <input type="hidden" name="car_id" value="<%= request.getAttribute("car_id") %>">

            <label>Car Name</label>
            <input type="text" name="car_name" value="<%= request.getAttribute("car_name") %>" required>

            <label>Brand</label>
            <input type="text" name="brand" value="<%= request.getAttribute("brand") %>" required>

            <label>Year</label>
            <input type="number" name="year" value="<%= request.getAttribute("year") %>" required>

            <label>Country</label>
            <input type="text" name="country" value="<%= request.getAttribute("country") %>" required>

            <label>Price</label>
            <input type="number" name="price" value="<%= request.getAttribute("price") %>" required>

            <button type="submit">Update Car</button>
        </form>

    </div>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>
