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

@WebServlet("/addQuestion")
public class AddQuestionServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int examId = Integer.parseInt(req.getParameter("exam_id"));
        String question = req.getParameter("question");

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(exam_id, question_text, type, marks) VALUES (?, ?, 'MCQ', 1)"
            );

            ps.setInt(1, examId);
            ps.setString(2, question);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("adminDashboard.jsp?msg=questionAdded");
    }
}