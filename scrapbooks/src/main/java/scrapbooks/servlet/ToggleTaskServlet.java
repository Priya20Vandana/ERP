package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/toggleTask")
public class ToggleTaskServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        int taskId = Integer.parseInt(req.getParameter("taskId"));
        String status = req.getParameter("status");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE task SET status=? WHERE task_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, taskId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/todo.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
