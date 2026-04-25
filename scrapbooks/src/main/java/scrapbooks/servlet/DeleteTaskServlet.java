package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteTask")
public class DeleteTaskServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        int taskId = Integer.parseInt(req.getParameter("taskId"));

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM task WHERE task_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, taskId);
            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/todo.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
