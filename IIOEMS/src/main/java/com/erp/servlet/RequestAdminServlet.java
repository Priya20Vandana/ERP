package com.erp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.util.DBConnection;

@WebServlet("/requestAdmin")
public class RequestAdminServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");

        try {
            Connection con = DBConnection.getConnection();

            // Get user_id
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT user_id FROM users WHERE email=?"
            );
            ps1.setString(1, email);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");

                // Insert request
                PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO admin_requests(user_id) VALUES(?)"
                );
                ps2.setInt(1, userId);

                ps2.executeUpdate();

                res.sendRedirect("studentDashboard.jsp?msg=requested");

            }

        } catch (SQLIntegrityConstraintViolationException e) {
            res.sendRedirect("studentDashboard.jsp?msg=already");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}