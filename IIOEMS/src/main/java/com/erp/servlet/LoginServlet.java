package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String role = UserDAO.login(email, password);

        if (role != null) {

            HttpSession session = req.getSession();
            session.setAttribute("email", email);
            session.setAttribute("role", role);

            if (role.equals("ADMIN")) {
                res.sendRedirect("adminDashboard.jsp");
            } else {
                res.sendRedirect("studentDashboard.jsp");
            }

        } else {
            res.getWriter().println("Invalid Login");
        }
    }
}