<%@ page import="java.sql.*" %>
<%@ page import="scrapbooks.DBConnection" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    int scrapbookId = Integer.parseInt(request.getParameter("id"));

    String title = "";
    String description = "";

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM scrapbook WHERE scrapbook_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, scrapbookId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            title = rs.getString("title");
            description = rs.getString("description");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Scrapbook</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>

body {
    margin: 0;
    font-family: 'Inter', sans-serif;
    background: #E2CBA7;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

/* Card */
.edit-card {
    background: #FFE1AF;
    padding: 50px;
    border-radius: 30px;
    width: 500px;
    box-shadow: 0 20px 40px rgba(0,0,0,0.2);
    border: 2px solid #E2B59A;
}

.edit-card h2 {
    text-align: center;
    color: #B77466;
    margin-bottom: 30px;
    font-size: 28px;
}

/* Inputs */
.edit-card input,
.edit-card textarea {
    width: 100%;
    padding: 15px 18px;
    margin-bottom: 20px;
    border-radius: 20px;
    border: none;
    outline: none;
    font-size: 15px;
    background: white;
    box-shadow: inset 0 2px 6px rgba(0,0,0,0.05);
}

.edit-card textarea {
    resize: none;
    height: 100px;
}

/* Button */
.edit-card button {
    width: 100%;
    padding: 14px;
    border-radius: 30px;
    border: none;
    font-weight: bold;
    background: linear-gradient(135deg, #B77466, #957C62);
    color: white;
    cursor: pointer;
    transition: 0.3s ease;
}

.edit-card button:hover {
    transform: translateY(-2px);
    box-shadow: 0 10px 20px rgba(0,0,0,0.3);
}

/* Back link */
.back-link {
    display: block;
    text-align: center;
    margin-top: 20px;
    text-decoration: none;
    color: #957C62;
    font-weight: bold;
    transition: 0.3s;
}

.back-link:hover {
    color: #B77466;
}

</style>
</head>

<body>

<div class="edit-card">

    <h2>Edit Scrapbook</h2>

    <form action="<%= request.getContextPath() %>/updateScrapbook" method="post">

        <input type="hidden" name="id" value="<%= scrapbookId %>">

        <input type="text" name="title" value="<%= title %>" required>

        <textarea name="description"><%= description %></textarea>

        <button type="submit">Update Scrapbook</button>

    </form>

    <a href="<%= request.getContextPath() %>/viewScrapbooks.jsp" class="back-link">
         Back to Scrapbooks
    </a>

</div>

</body>
</html>
