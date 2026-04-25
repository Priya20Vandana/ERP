package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.erp.dao.CompanyDAO;

@WebServlet("/addCompany")
public class AddCompanyServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("company_name");
        String location = req.getParameter("location");
        double cgpa = Double.parseDouble(req.getParameter("cgpa"));

        // ✅ Call DAO (NO DB CODE HERE)
        CompanyDAO.addCompany(name, location, cgpa);

        res.sendRedirect("addCompany.jsp?msg=success");
    }
}