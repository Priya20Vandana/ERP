<%@ page import="java.sql.*" %>

<html>
<head>
<meta charset="UTF-8">
<title>Customer Details</title>
</head>

<body>

<h2>Customer Details</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Mobile</th>
    <th>Action</th>
</tr>

<%
Connection con = null;

try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

    Statement stmt = con.createStatement();
    ResultSet rs = stmt.executeQuery("SELECT * FROM customer");

    while(rs.next()) {
%>

<tr>
    <td><%= rs.getInt(1) %></td>
    <td><%= rs.getString(2) %></td>
    <td><%= rs.getString(3) %></td>
    <td><%= rs.getString(4) %></td>

    <td>
        <!-- DELETE -->
        <a href="CustomerServlet?action=Delete&id=<%= rs.getInt(1) %>">Delete</a>

        <!-- UPDATE (LOAD FORM BELOW) -->
        <a href="Display_customer.jsp?editId=<%= rs.getInt(1) %>">Update</a>
    </td>
</tr>

<%
    }
} catch(Exception e) {
    out.println(e);
}
%>

</table>

<hr>

<%
/* 🔥 SHOW UPDATE FORM IF editId IS PRESENT */
String editId = request.getParameter("editId");

if(editId != null) {

    try {
        Connection con2 = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

        PreparedStatement ps = con2.prepareStatement(
            "SELECT * FROM customer WHERE cust_id=?");

        ps.setInt(1, Integer.parseInt(editId));

        ResultSet rs2 = ps.executeQuery();

        if(rs2.next()) {
%>

<h3>Update Customer</h3>

<form action="CustomerServlet" method="post">

ID: <input type="text" name="id" value="<%= rs2.getInt(1) %>" readonly><br><br>

Name: <input type="text" name="name" value="<%= rs2.getString(2) %>"><br><br>

Email: <input type="text" name="email" value="<%= rs2.getString(3) %>"><br><br>

Mobile: <input type="text" name="mobile" value="<%= rs2.getString(4) %>"><br><br>

<input type="submit" name="action" value="Update">

</form>

<%
        }
    } catch(Exception e) {
        out.println(e);
    }
}
%>

</body>
</html>