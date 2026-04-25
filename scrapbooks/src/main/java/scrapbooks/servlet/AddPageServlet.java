package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addPage")
@MultipartConfig
public class AddPageServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        int scrapbookId = Integer.parseInt(req.getParameter("scrapbookId"));
        String content = req.getParameter("content");

        Part imagePart = req.getPart("image");
        Part videoPart = req.getPart("video");

        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        String imagePath = null;
        String videoPath = null;

        // Save image if exists
        if (imagePart != null && imagePart.getSize() > 0) {
            String imageName = imagePart.getSubmittedFileName();
            imagePart.write(uploadPath + File.separator + imageName);
            imagePath = "uploads/" + imageName;
        }

        // Save video if exists
        if (videoPart != null && videoPart.getSize() > 0) {
            String videoName = videoPart.getSubmittedFileName();
            videoPart.write(uploadPath + File.separator + videoName);
            videoPath = "uploads/" + videoName;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO page (content, image_path, video_path, page_date, scrapbook_id) " +
                         "VALUES (?, ?, ?, CURDATE(), ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, content);
            ps.setString(2, imagePath);
            ps.setString(3, videoPath);
            ps.setInt(4, scrapbookId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() + 
                    "/viewPages.jsp?scrapbookId=" + scrapbookId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
