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

@WebServlet("/UserViewCarsServlet")
public class UserViewCarsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");

        // 🔐 Only logged-in users can view cars
        if (role == null || !"user".equalsIgnoreCase(role)) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<String[]> cars = new ArrayList<>();

        String sql =
            "SELECT car_id, car_name, brand, country, price, status " +
            "FROM cars";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cars.add(new String[] {
                    String.valueOf(rs.getInt("car_id")),   // car[0]
                    rs.getString("car_name"),               // car[1]
                    rs.getString("brand"),                  // car[2]
                    rs.getString("country"),                // car[3]
                    String.valueOf(rs.getDouble("price")),  // car[4]
                    rs.getString("status")                  // car[5]
                });
            }

            request.setAttribute("cars", cars);
            request.getRequestDispatcher("userViewCars.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading cars");
        }
    }
}
