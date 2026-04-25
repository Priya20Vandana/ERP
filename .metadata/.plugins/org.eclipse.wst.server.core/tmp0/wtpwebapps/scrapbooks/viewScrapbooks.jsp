<%@ page import="java.sql.*" %>
<%@ page import="scrapbooks.DBConnection" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    int userId = (int) sessionObj.getAttribute("userId");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Scrapbooks</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/dashboard.css">

    <style>
        .scrapbook-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            gap: 25px;
            margin-top: 30px;
        }

        .scrapbook-card {
            background: #FFE1AF;
            padding: 20px;
            border-radius: 15px;
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
            border: 2px solid #E2B59A;
        }

        .scrapbook-card img {
            width: 100%;
            border-radius: 12px;
            margin-top: 10px;
            height: 200px;
            object-fit: cover;
        }

        .action-buttons {
            margin-top: 15px;
            display: flex;
            justify-content: space-between;
        }

        .btn-edit {
            background: #E2B59A;
            color: #957C62;
            padding: 8px 15px;
            border-radius: 20px;
            text-decoration: none;
            font-weight: bold;
        }

        .btn-delete {
            background: #B77466;
            color: white;
            padding: 8px 15px;
            border-radius: 20px;
            text-decoration: none;
            font-weight: bold;
        }

        .btn-delete:hover {
            background: #957C62;
        }
    </style>
</head>
<body>

<div class="navbar">
    <h2>My Scrapbooks</h2>
   <a href="<%= request.getContextPath() %>/dashboard.jsp">Back</a>

</div>

<div class="container">
    <div style="width:90%;">

        <div class="scrapbook-grid">

<%
    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM scrapbook WHERE user_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            int scrapbookId = rs.getInt("scrapbook_id");
            String title = rs.getString("title");
            String description = rs.getString("description");
            String imagePath = rs.getString("image_path");
%>

            <div class="scrapbook-card">

                <h3><%= title %></h3>
                <p><%= description %></p>

                <img src="<%= request.getContextPath() %>/<%= imagePath %>">

                <div class="action-buttons">

                    <a href="<%= request.getContextPath() %>/editScrapbook.jsp?id=<%= scrapbookId %>" 
   class="btn-edit">

                         Edit
                    </a>
                    
                    <a href="<%= request.getContextPath() %>/viewPages.jsp?scrapbookId=<%= scrapbookId %>" 
   class="btn-edit">
    View Pages
</a>
                    

                    <a href="<%= request.getContextPath() %>/deleteScrapbook?id=<%= scrapbookId %>"
                       class="btn-delete"
                       onclick="return confirm('Are you sure you want to delete this scrapbook?');">
                         Delete
                    </a>

                </div>

            </div>

<%
        }

    } catch(Exception e) {
        e.printStackTrace();
    }
%>

        </div>

    </div>
</div>

</body>
</html>
