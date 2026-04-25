package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/createScrapbook")
@MultipartConfig
public class CreateScrapbookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        String title = req.getParameter("title");
        String description = req.getParameter("description");

        // Handle file upload
        Part filePart = req.getPart("image");
        String fileName = filePart.getSubmittedFileName();

        // Save location (inside project folder)
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        String filePath = uploadPath + File.separator + fileName;
        filePart.write(filePath);

        // Store relative path in DB
        String dbImagePath = "uploads/" + fileName;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO scrapbook (title, description, created_date, user_id, image_path) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, description);
            ps.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            ps.setInt(4, userId);
            ps.setString(5, dbImagePath);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + "/dashboard.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
