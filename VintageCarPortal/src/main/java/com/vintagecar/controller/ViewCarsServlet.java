package com.vintagecar.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vintagecar.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewCarsServlet")
public class ViewCarsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");

        // 🔐 Only admin can view all cars
        if (role == null || !"admin".equalsIgnoreCase(role)) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<String[]> cars = new ArrayList<>();

        String sql = "SELECT car_id, car_name, brand, year, country, price, status FROM cars";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cars.add(new String[] {
                    String.valueOf(rs.getInt("car_id")),
                    rs.getString("car_name"),
                    rs.getString("brand"),
                    String.valueOf(rs.getInt("year")),
                    rs.getString("country"),
                    String.valueOf(rs.getDouble("price")),
                    rs.getString("status")
                });
            }

            request.setAttribute("cars", cars);
            request.getRequestDispatcher("viewCars.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading cars");
        }
    }
}
