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

@WebServlet("/addOption")
public class AddOptionServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int qid = Integer.parseInt(req.getParameter("question_id"));
        int correct = Integer.parseInt(req.getParameter("correct"));

        String[] opts = {
            req.getParameter("opt1"),
            req.getParameter("opt2"),
            req.getParameter("opt3"),
            req.getParameter("opt4")
        };

        try (Connection con = DBConnection.getConnection()) {

            for (int i = 0; i < 4; i++) {

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO options(question_id, option_text, is_correct) VALUES (?,?,?)"
                );

                ps.setInt(1, qid);
                ps.setString(2, opts[i]);
                ps.setBoolean(3, (i + 1) == correct);

                ps.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("adminDashboard.jsp?msg=optionsAdded");
    }
}