package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.erp.dao.ExamDAO;

@WebServlet("/exam")
public class ExamServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int examId = Integer.parseInt(req.getParameter("examId"));

        req.setAttribute("questions", ExamDAO.getQuestions(examId));

        req.getRequestDispatcher("exam.jsp").forward(req, res);
    }
}