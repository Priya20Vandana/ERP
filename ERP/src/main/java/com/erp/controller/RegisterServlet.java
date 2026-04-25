package com.erp.controller;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");   // 🔥 NEW

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ERP_db", "root", "vandana");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(name, email, password, role) VALUES (?, ?, ?, ?)");

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);   // 🔥 dynamic role

            int i = ps.executeUpdate();

            if (i > 0) {

                // Optional: create session after signup
                HttpSession session = request.getSession();
                session.setAttribute("username", name);

                // 🔥 Better: redirect to login instead of dashboard
                response.sendRedirect("login.jsp");

            } else {
                response.getWriter().println("Registration Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();

            // 🔥 Show error on browser (helps debugging)
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}