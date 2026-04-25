package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deletePage")
public class DeletePageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int pageId = Integer.parseInt(req.getParameter("pageId"));
        int scrapbookId = Integer.parseInt(req.getParameter("scrapbookId"));

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM page WHERE page_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, pageId);

            int rows = ps.executeUpdate();

            System.out.println("Rows deleted: " + rows);

            res.sendRedirect(req.getContextPath() + 
                    "/viewPages.jsp?scrapbookId=" + scrapbookId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
