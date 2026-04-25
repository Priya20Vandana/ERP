package com.erp.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ReportDAO;

@WebServlet("/reports")
public class ReportServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Admin security check
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            res.sendRedirect("login.jsp");
            return;
        }

        req.setAttribute("selectedStudents",
                ReportDAO.getSelectedStudents());

        req.setAttribute("applicationCounts",
                ReportDAO.getApplicationCount());

        RequestDispatcher rd = req.getRequestDispatcher("reports.jsp");
        rd.forward(req, res);
    }
}