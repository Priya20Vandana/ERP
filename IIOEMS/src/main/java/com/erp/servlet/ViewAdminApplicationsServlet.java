package com.erp.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.AdminApplicationDAO;

@WebServlet("/manageApplications")
public class ViewAdminApplicationsServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Security check
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            res.sendRedirect("login.jsp");
            return;
        }

        req.setAttribute("applications",
                AdminApplicationDAO.getAllApplications());

        RequestDispatcher rd = req.getRequestDispatcher("manageApplications.jsp");
        rd.forward(req, res);
    }
}