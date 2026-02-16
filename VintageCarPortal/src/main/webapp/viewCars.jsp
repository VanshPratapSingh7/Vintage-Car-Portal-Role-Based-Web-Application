<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>View Cars</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="dashboard">

        <h2>Vintage Cars List</h2>
        <p class="message">Manage all registered vintage cars</p>

        <div class="table-container">
            <table>
                <tr>
                    <th>ID</th>
                    <th>Car Name</th>
                    <th>Brand</th>
                    <th>Year</th>
                    <th>Country</th>
                    <th>Price</th>
                    <th>Action</th>
                </tr>

                <%
                    List<String[]> cars = (List<String[]>) request.getAttribute("cars");
                    if (cars != null) {
                        for (String[] car : cars) {
                %>
                <tr>
                    <td><%= car[0] %></td>
                    <td><%= car[1] %></td>
                    <td><%= car[2] %></td>
                    <td><%= car[3] %></td>
                    <td><%= car[4] %></td>
                    <td><%= car[5] %></td>
                    <td>
                        <a href="EditCarServlet?id=<%= car[0] %>">Edit</a> |
                        <a href="DeleteCarServlet?id=<%= car[0] %>"
                           onclick="return confirm('Are you sure?')">Delete</a>
                    </td>
                </tr>
                <%
                        }
                    }
                %>

            </table>
        </div>

        <p class="message">
            <a href="admin.jsp">⬅ Back to Admin</a>
        </p>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
