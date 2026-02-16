package com.vintagecar.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vintagecar.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/EditCarServlet")
public class EditCarServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");

        // 🔐 Only admin can edit cars
        if (role == null || !"admin".equalsIgnoreCase(role)) {
            response.sendRedirect("login.jsp");
            return;
        }

        int carId;
        try {
            carId = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendRedirect("ViewCarsServlet");
            return;
        }

        String sql =
            "SELECT car_id, car_name, brand, year, country, price, status " +
            "FROM cars WHERE car_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, carId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                request.setAttribute("car_id", rs.getInt("car_id"));
                request.setAttribute("car_name", rs.getString("car_name"));
                request.setAttribute("brand", rs.getString("brand"));
                request.setAttribute("year", rs.getInt("year"));
                request.setAttribute("country", rs.getString("country"));
                request.setAttribute("price", rs.getDouble("price"));
                request.setAttribute("status", rs.getString("status"));

                request.getRequestDispatcher("editCar.jsp")
                       .forward(request, response);
            } else {
                // Invalid car id
                response.sendRedirect("ViewCarsServlet");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading car for edit");
        }
    }
}
