package scrapbooks.servlet;

import scrapbooks.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        System.out.println("Login servlet called ❤️");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM `user` WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String username = rs.getString("username");
                int userId = rs.getInt("user_id");   // Make sure column name is correct

                HttpSession session = req.getSession();
                session.setAttribute("username", username);
                session.setAttribute("email", email);
                session.setAttribute("userId", userId);

                res.sendRedirect(req.getContextPath() + "/dashboard.jsp");

            } else {

                res.sendRedirect(req.getContextPath() + "/login.html");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        res.sendRedirect(req.getContextPath() + "/login.html");
    }
}

