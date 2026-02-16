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

@WebServlet("/BuyCarServlet")
public class BuyCarServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer buyerId = (Integer) session.getAttribute("user_id");

        // 🔐 Must be logged in
        if (buyerId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int carId = Integer.parseInt(request.getParameter("id"));

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                "UPDATE cars SET status='Sold', buyer_id=? " +
                "WHERE car_id=? AND status='Available'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, buyerId);
            ps.setInt(2, carId);

            int updated = ps.executeUpdate();

            if (updated == 0) {
                // Car already sold or invalid
                response.sendRedirect("UserViewCarsServlet?error=unavailable");
            } else {
                response.sendRedirect("UserViewCarsServlet");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while buying car");
        }
    }
}
