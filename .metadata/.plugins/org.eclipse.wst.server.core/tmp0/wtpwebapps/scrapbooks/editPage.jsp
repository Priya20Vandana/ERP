<%@ page import="java.sql.*" %>
<%@ page import="scrapbooks.DBConnection" %>

<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    int pageId = Integer.parseInt(request.getParameter("pageId"));
    int scrapbookId = Integer.parseInt(request.getParameter("scrapbookId"));

    String content = "";

    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT content FROM page WHERE page_id=?");
        ps.setInt(1, pageId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            content = rs.getString("content");
        }

    } catch(Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Page</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>

body {
    font-family: 'Inter', sans-serif;
    background: #E2CBA7;
    padding: 60px;
}

.card {
    background: linear-gradient(135deg, rgba(183,116,102,0.2), rgba(149,124,98,0.2));
    backdrop-filter: blur(20px);
    padding: 50px;
    border-radius: 30px;
    max-width: 700px;
    margin: auto;
    box-shadow: 0 20px 40px rgba(0,0,0,0.15);
}

h2 {
    color: #B77466;
    margin-bottom: 30px;
}

textarea {
    width: 100%;
    padding: 18px;
    border-radius: 20px;
    border: none;
    margin-bottom: 25px;
    min-height: 150px;
    font-size: 15px;
    outline: none;
}

input[type="file"] {
    margin-bottom: 20px;
}

button {
    background: #B77466;
    color: white;
    padding: 12px 30px;
    border: none;
    border-radius: 30px;
    cursor: pointer;
    transition: 0.3s ease;
}

button:hover {
    background: #957C62;
}

</style>
</head>

<body>

<div class="card">

<h2>Edit Scrapbook Page</h2>

<form action="<%= request.getContextPath() %>/updatePage" 
      method="post" 
      enctype="multipart/form-data">

    <input type="hidden" name="pageId" value="<%= pageId %>">
    <input type="hidden" name="scrapbookId" value="<%= scrapbookId %>">

    <textarea name="content"><%= content %></textarea>

    <label>Add / Replace Image:</label><br>
    <input type="file" name="image"><br>

    <label>Add / Replace Video:</label><br>
    <input type="file" name="video"><br><br>

    <button type="submit">Update Page</button>

</form>

</div>

</body>
</html>
