package com.erp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.InternshipDAO;
import com.erp.util.DBConnection;

@WebServlet("/viewInternships")
public class ViewInternshipsServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");

        try {
            Connection con = DBConnection.getConnection();

            // get student cgpa
            PreparedStatement ps = con.prepareStatement(
                "SELECT s.cgpa FROM students s JOIN users u ON s.user_id=u.user_id WHERE u.email=?"
            );
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            double cgpa = 0;
            if (rs.next()) {
                cgpa = rs.getDouble("cgpa");
            }

            // fetch internships
            req.setAttribute("internships", InternshipDAO.getInternships(cgpa));

            RequestDispatcher rd = req.getRequestDispatcher("viewInternships.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}