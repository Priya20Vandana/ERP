package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.erp.dao.InternshipDAO;

@WebServlet("/addInternship")
public class AddInternshipServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int companyId = Integer.parseInt(req.getParameter("company_id"));
        String role = req.getParameter("role");
        double stipend = Double.parseDouble(req.getParameter("stipend"));
        String deadline = req.getParameter("deadline");

        // ✅ Call DAO
        boolean result = InternshipDAO.addInternship(companyId, role, stipend, deadline);

        // ✅ Handle response
        if (result) {
            res.sendRedirect("addInternship.jsp?msg=success");
        } else {
            res.sendRedirect("addInternship.jsp?msg=error");
        }
    }
}