package com.erp.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.erp.dao.ExamDAO;

@WebServlet("/submitExam")
public class SubmitExamServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // ✅ Safe check
        Object attemptObj = session.getAttribute("attemptId");
        if (attemptObj == null) {
            res.sendRedirect("studentDashboard.jsp?msg=sessionExpired");
            return;
        }

        int attemptId = (int) attemptObj;

        // ✅ Prevent duplicate submission
        if (session.getAttribute("submitted") != null) {
            res.sendRedirect("studentDashboard.jsp?msg=alreadySubmitted");
            return;
        }

        int examId = 1; // later can be dynamic

        List<Map<String, Object>> questions = ExamDAO.getQuestions(examId);

        // ✅ Save answers
        for (Map<String, Object> q : questions) {

            int qid = (int) q.get("id");
            String ans = req.getParameter("q" + qid);

            if (ans != null) {
                int optionId = Integer.parseInt(ans);
                ExamDAO.saveAnswer(attemptId, qid, optionId);
            }
        }

        // ✅ Mark attempt as submitted
        ExamDAO.submitAttempt(attemptId);

        // ✅ Calculate score
        int score = ExamDAO.calculateScore(attemptId);

        // ✅ Prevent resubmission
        session.setAttribute("submitted", true);

        // ✅ (Optional but recommended) Audit log
        try {
            int userId = ExamDAO.getUserId((String) session.getAttribute("email"));
            ExamDAO.logAction(userId, "Exam Submitted",
                    req.getRemoteAddr(),
                    req.getHeader("User-Agent"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("result.jsp?score=" + score);
    }
}