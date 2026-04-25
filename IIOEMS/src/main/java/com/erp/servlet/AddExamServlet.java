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

@WebServlet("/addExam")
public class AddExamServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("exam_name");
        int duration = Integer.parseInt(req.getParameter("duration"));
        String start = req.getParameter("start_time");
        String end = req.getParameter("end_time");
        int total = Integer.parseInt(req.getParameter("total_marks"));

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO exams(exam_name, duration, start_time, end_time, total_marks) VALUES (?,?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setInt(2, duration);
            ps.setString(3, start);
            ps.setString(4, end);
            ps.setInt(5, total);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("adminDashboard.jsp?msg=examCreated");
    }
}