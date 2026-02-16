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

@WebServlet("/UpdateCarServlet")
public class UpdateCarServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int carId = Integer.parseInt(request.getParameter("car_id"));
        String carName = request.getParameter("car_name");
        String brand = request.getParameter("brand");
        int year = Integer.parseInt(request.getParameter("year"));
        String country = request.getParameter("country");
        double price = Double.parseDouble(request.getParameter("price"));
        String status = request.getParameter("status");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE cars SET car_name=?, brand=?, year=?, country=?, price=?, status=? WHERE car_id=?"
            );

            ps.setString(1, carName);
            ps.setString(2, brand);
            ps.setInt(3, year);
            ps.setString(4, country);
            ps.setDouble(5, price);
            ps.setString(6, status);
            ps.setInt(7, carId);

            ps.executeUpdate();
            response.sendRedirect("ViewCarsServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Update failed");
        }
    }
}
