package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteScrapbook")
public class DeleteScrapbookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int scrapbookId = Integer.parseInt(req.getParameter("id"));

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM scrapbook WHERE scrapbook_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, scrapbookId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/viewScrapbooks.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
