package com.erp.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ExamUploadDAO;

@WebServlet("/uploadExam")
public class UploadExamServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // 🔐 Admin check (VERY IMPORTANT)
        if (session.getAttribute("email") == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {

            res.sendRedirect("login.jsp");
            return;
        }

        // 📥 Get JSON data from form
        String jsonData = req.getParameter("examData");

        if (jsonData == null || jsonData.trim().isEmpty()) {
            res.sendRedirect("adminDashboard.jsp?msg=invalidJson");
            return;
        }

        try {
            // ✅ Call DAO (MVC follows here)
            ExamUploadDAO.uploadExam(jsonData);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("adminDashboard.jsp?msg=error");
            return;
        }

        // ✅ Success
        res.sendRedirect("adminDashboard.jsp?msg=examUploaded");
    }
}