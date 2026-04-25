<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, com.erp.util.DBConnection" %>
<%@ page session="true" %>

<%
    if (session.getAttribute("email") == null || 
        !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Internship</title>

<style>
body {
    font-family: Poppins;
    background: #f4f5f7;
}

.container {
    padding: 40px;
}

.form-box {
    background: white;
    padding: 30px;
    border-radius: 15px;
    width: 400px;
}

input, select {
    width: 100%;
    padding: 12px;
    margin: 10px 0;
    border-radius: 10px;
    border: 1px solid #ccc;
}

button {
    width: 100%;
    padding: 12px;
    background: #7b2ff7;
    color: white;
    border: none;
    border-radius: 10px;
    cursor: pointer;
}
</style>
</head>

<body>

<div class="container">
    <h2>Add Internship</h2>

    <div class="form-box">
        <form action="addInternship" method="post">

            <!-- Company Dropdown -->
            <select name="company_id" required>
                <option value="">Select Company</option>

                <%
                try {
                    Connection con = DBConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM companies");
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                %>
                    <option value="<%= rs.getInt("company_id") %>">
                        <%= rs.getString("company_name") %>
                    </option>
                <%
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                %>

            </select>

            <input type="text" name="role" placeholder="Role" required>
            <input type="number" name="stipend" placeholder="Stipend" required>
            <input type="date" name="deadline" required>

            <button type="submit">Add Internship</button>
        </form>
    </div>
</div>

<script>
let msg = "<%= request.getParameter("msg") %>";

if (msg === "success") {
    alert("Internship added successfully!");
}
</script>

</body>
</html>