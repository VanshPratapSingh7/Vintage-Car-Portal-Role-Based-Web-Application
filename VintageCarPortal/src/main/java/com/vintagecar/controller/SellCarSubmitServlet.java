package com.vintagecar.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.vintagecar.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/SellCarSubmitServlet")
public class SellCarSubmitServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String carName = request.getParameter("car_name");
        String brand = request.getParameter("brand");
        int year = Integer.parseInt(request.getParameter("year"));
        String country = request.getParameter("country");
        double price = Double.parseDouble(request.getParameter("price"));

        HttpSession session = request.getSession();
        Integer sellerId = (Integer) session.getAttribute("user_id");

        // Safety check
        if (sellerId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO cars (car_name, brand, year, country, price, status, seller_id) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, carName);
            ps.setString(2, brand);
            ps.setInt(3, year);
            ps.setString(4, country);
            ps.setDouble(5, price);
            ps.setString(6, "Available");
            ps.setInt(7, sellerId);

            ps.executeUpdate();

            response.sendRedirect("user.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error selling car");
        }
    }
}
