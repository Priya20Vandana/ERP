package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addTask")
public class AddTaskServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        String taskTitle = req.getParameter("task_title");
        String dueDate = req.getParameter("due_date");


        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO task (task_title, status, due_date, user_id) VALUES (?, 'Pending', CURDATE(), ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, taskTitle);
            ps.setInt(2, userId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/todo.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
