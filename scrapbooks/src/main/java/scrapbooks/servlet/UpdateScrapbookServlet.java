package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/updateScrapbook")
public class UpdateScrapbookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int scrapbookId = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String description = req.getParameter("description");

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE scrapbook SET title=?, description=? WHERE scrapbook_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, description);
            ps.setInt(3, scrapbookId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/viewScrapbooks.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
