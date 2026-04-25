package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        System.out.println("Register servlet called ❤️");

        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {

            Connection con = DBConnection.getConnection();

            String sql =
              "INSERT INTO `user` (username,email,password) VALUES (?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            int i = ps.executeUpdate();

            if (i > 0) {

                // ✅ Create session (Auto login)
                HttpSession session = req.getSession();
                session.setAttribute("username", username);
                session.setAttribute("email", email);

                // Go to dashboard
                res.sendRedirect(req.getContextPath() + "/dashboard.jsp");

            } else {

                res.sendRedirect(req.getContextPath() + "/register.html");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
