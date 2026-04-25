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

@WebServlet("/updatePage")
@MultipartConfig
public class UpdatePageServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        try {

            int pageId = Integer.parseInt(req.getParameter("pageId"));
            int scrapbookId = Integer.parseInt(req.getParameter("scrapbookId"));
            String content = req.getParameter("content");

            Part imagePart = req.getPart("image");
            Part videoPart = req.getPart("video");

            String imagePath = null;
            String videoPath = null;

            // ✅ Correct upload folder inside webapp
            String uploadPath = getServletContext().getRealPath("/uploads");
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            // Save image
            if (imagePart != null && imagePart.getSize() > 0) {
                String fileName = System.currentTimeMillis() + "_" + imagePart.getSubmittedFileName();
                imagePart.write(uploadPath + File.separator + fileName);
                imagePath = "uploads/" + fileName;
            }

            // Save video
            if (videoPart != null && videoPart.getSize() > 0) {
                String fileName = System.currentTimeMillis() + "_" + videoPart.getSubmittedFileName();
                videoPart.write(uploadPath + File.separator + fileName);
                videoPath = "uploads/" + fileName;
            }

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE page SET content=?, "
                       + (imagePath != null ? "image_path=?, " : "")
                       + (videoPath != null ? "video_path=?, " : "")
                       + "page_date=CURDATE() WHERE page_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            int index = 1;
            ps.setString(index++, content);

            if (imagePath != null)
                ps.setString(index++, imagePath);

            if (videoPath != null)
                ps.setString(index++, videoPath);

            ps.setInt(index, pageId);

            ps.executeUpdate();

            res.sendRedirect(req.getContextPath() +
                    "/viewPages.jsp?scrapbookId=" + scrapbookId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
