<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<title>Vintage Car Collection</title>
</head>

<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="dashboard">

        <h2>Vintage Car Collection</h2>
        <p class="message">Choose your dream classic</p>

        <div class="table-container">
            <table>
                <tr>
                    <th>Car Name</th>
                    <th>Brand</th>
                    <th>Country</th>
                    <th>Price</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>

                <%
                    List<String[]> cars = (List<String[]>) request.getAttribute("cars");

                    if (cars != null && !cars.isEmpty()) {
                        for (String[] car : cars) {
                %>
                <tr>
                    <td><%= car[1] %></td>
                    <td><%= car[2] %></td>
                    <td><%= car[3] %></td>
                    <td>₹ <%= car[4] %></td>
                    <td><%= car[5] %></td>
                    <td>
                        <% if ("Available".equalsIgnoreCase(car[5])) { %>
                            <a href="<%= request.getContextPath() %>/BuyCarServlet?id=<%= car[0] %>">
                                Buy Now
                            </a>
                        <% } else { %>
                            Sold
                        <% } %>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="6">No cars available right now.</td>
                </tr>
                <%
                    }
                %>

            </table>
        </div>

    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>
