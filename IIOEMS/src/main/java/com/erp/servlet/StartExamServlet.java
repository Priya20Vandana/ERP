package com.erp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ExamDAO;
import com.erp.util.DBConnection;

@WebServlet("/startExam")
public class StartExamServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        if (session.getAttribute("email") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        String email = (String) session.getAttribute("email");
        int examId = 1; // can be dynamic later

        try (Connection con = DBConnection.getConnection()) {

            int userId = ExamDAO.getUserId(email);

            // ✅ Already attempted check
            if (ExamDAO.hasAttempted(userId, examId)) {
                res.sendRedirect("studentDashboard.jsp?msg=alreadyAttempted");
                return;
            }

            // ✅ Time validation
            PreparedStatement ps = con.prepareStatement(
                "SELECT start_time, end_time FROM exams WHERE exam_id=?"
            );
            ps.setInt(1, examId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Timestamp start = rs.getTimestamp("start_time");
                Timestamp end = rs.getTimestamp("end_time");
                Timestamp now = new Timestamp(System.currentTimeMillis());

                if (now.before(start)) {
                    res.sendRedirect("studentDashboard.jsp?msg=examNotStarted");
                    return;
                }

                if (now.after(end)) {
                    res.sendRedirect("studentDashboard.jsp?msg=examEnded");
                    return;
                }
            }

            // ✅ Create attempt
            int attemptId = ExamDAO.createAttempt(userId, examId);
            session.setAttribute("attemptId", attemptId);

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("exam?examId=" + examId);
    }
}