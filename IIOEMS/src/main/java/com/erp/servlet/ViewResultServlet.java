package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ExamDAO;

@WebServlet("/result")
public class ViewResultServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");

        try {
            int userId = ExamDAO.getUserId(email);
            int score = ExamDAO.getLastScore(userId);

            req.setAttribute("score", score);

        } catch (Exception e) {
            e.printStackTrace();
        }

        req.getRequestDispatcher("result.jsp").forward(req, res);
    }
}