package com.erp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.erp.util.DBConnection;

@WebServlet("/updateApplicationStatus")
public class UpdateApplicationStatusServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int appId = Integer.parseInt(req.getParameter("application_id"));
        String status = req.getParameter("status");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE applications SET status=? WHERE application_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, appId);

            ps.executeUpdate();

            res.sendRedirect("manageApplications.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}