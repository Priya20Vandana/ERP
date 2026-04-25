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

@WebServlet("/applyInternship")
public class ApplyInternshipServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");

        int internshipId = Integer.parseInt(req.getParameter("internship_id"));

        try {
            Connection con = DBConnection.getConnection();

            // Get student_id
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT s.student_id FROM students s JOIN users u ON s.user_id=u.user_id WHERE u.email=?"
            );
            ps1.setString(1, email);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int studentId = rs.getInt("student_id");

                PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO applications(student_id, internship_id) VALUES (?,?)"
                );
                ps2.setInt(1, studentId);
                ps2.setInt(2, internshipId);

                ps2.executeUpdate();

                res.sendRedirect("viewInternships.jsp?msg=applied");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            res.sendRedirect("viewInternships.jsp?msg=already");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}