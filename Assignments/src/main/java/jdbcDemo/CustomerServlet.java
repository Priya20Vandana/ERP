package jdbcDemo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class CustomerServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    doPost(req, res);  // reuse same logic
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    String action = req.getParameter("action");

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps;

	        if(action.equals("Add")) {

	            int id = Integer.parseInt(req.getParameter("id"));
	            String name = req.getParameter("name");
	            String email = req.getParameter("email");
	            String mobile = req.getParameter("mobile");

	            ps = con.prepareStatement(
	                "INSERT INTO customer VALUES(?,?,?,?)");

	            ps.setInt(1, id);
	            ps.setString(2, name);
	            ps.setString(3, email);
	            ps.setString(4, mobile);

	            ps.executeUpdate();
	        }

	        else if(action.equals("Update")) {

	            int id = Integer.parseInt(req.getParameter("id"));
	            String name = req.getParameter("name");
	            String email = req.getParameter("email");
	            String mobile = req.getParameter("mobile");

	            ps = con.prepareStatement(
	                "UPDATE customer SET name=?, email=?, mobile=? WHERE cust_id=?");

	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, mobile);
	            ps.setInt(4, id);

	            int rows = ps.executeUpdate();
	            System.out.println("Updated rows: " + rows);
	        }

	        else if(action.equals("Delete")) {

	            int id = Integer.parseInt(req.getParameter("id"));

	            ps = con.prepareStatement(
	                "DELETE FROM customer WHERE cust_id=?");

	            ps.setInt(1, id);

	            ps.executeUpdate();
	        }

	        res.sendRedirect("Display_customer.jsp");

	    } catch(Exception e) {
	        e.printStackTrace();
	        res.getWriter().println(e);
	    }
	}
}