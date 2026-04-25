package com.erp.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ApplicationDAO;

@WebServlet("/myApplications")
public class ViewApplicationsServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");

        req.setAttribute("applications",
                ApplicationDAO.getApplications(email));

        RequestDispatcher rd = req.getRequestDispatcher("myApplications.jsp");
        rd.forward(req, res);
    }
}