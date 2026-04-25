import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Display_Servlet")
public class Display_Servlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            out.print("<html><head><title>Student Info</title></head><body>");
            out.print("<h2>Student List</h2>");
            out.print("<table border='1'>");

            out.print("<tr>");
            out.print("<th>ID</th>");
            out.print("<th>Name</th>");
            out.print("<th>Course</th>");
            out.print("</tr>");

            while (rs.next()) {
                out.print("<tr>");
                out.print("<td>" + rs.getInt("student_id") + "</td>");
                out.print("<td>" + rs.getString("name") + "</td>");
                out.print("<td>" + rs.getString("course") + "</td>");
                out.print("</tr>");
            }

            out.print("</table></body></html>");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}