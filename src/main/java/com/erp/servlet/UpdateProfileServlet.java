package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.StudentDAO;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        String email = (String) session.getAttribute("email");

        String course = req.getParameter("course");
        double cgpa = Double.parseDouble(req.getParameter("cgpa"));
        String phone = req.getParameter("phone");

        try {
            StudentDAO.updateProfile(email, course, cgpa, phone);
        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("studentDashboard.jsp?msg=profileUpdated");
    }
}