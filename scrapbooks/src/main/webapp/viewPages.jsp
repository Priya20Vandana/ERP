<%@ page import="java.sql.*" %>
<%@ page import="scrapbooks.DBConnection" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    int scrapbookId = Integer.parseInt(request.getParameter("scrapbookId"));
%>

<!DOCTYPE html>
<html>
<head>
    <title>Scrapbook Pages</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/dashboard.css">

    <style>
        .page-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
            gap: 30px;
            margin-top: 30px;
        }

        .page-card {
            background: #FFE1AF;
            padding: 20px;
            border-radius: 20px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.25);
            border: 2px solid #E2B59A;
        }

        .page-card img,
        .page-card video {
            width: 100%;
            margin-top: 15px;
            border-radius: 15px;
            max-height: 300px;
            object-fit: cover;
        }

        .action-buttons {
            margin-top: 15px;
            display: flex;
            justify-content: space-between;
        }

        .btn-edit {
            background: #E2B59A;
            padding: 8px 15px;
            border-radius: 20px;
            text-decoration: none;
            font-weight: bold;
            color: #957C62;
        }

        .btn-delete {
            background: #B77466;
            padding: 8px 15px;
            border-radius: 20px;
            text-decoration: none;
            font-weight: bold;
            color: white;
        }

        .add-page-wrapper {
            text-align: center;
            margin: 40px 0;
        }

        .add-page-btn {
            display: inline-block;
            padding: 18px 50px;
            font-size: 18px;
            font-weight: bold;
            border-radius: 50px;
            text-decoration: none;
            color: white;
            background: linear-gradient(135deg, #B77466, #957C62);
            box-shadow: 0 10px 25px rgba(0,0,0,0.3);
            transition: all 0.4s ease;
        }

        .add-page-btn:hover {
            transform: translateY(-4px);
            box-shadow: 0 15px 35px rgba(0,0,0,0.4);
        }
    </style>
</head>

<body>

<div class="navbar">
    <h2>Scrapbook Pages</h2>
    <a href="<%= request.getContextPath() %>/viewScrapbooks.jsp">Back</a>
</div>

<div class="container">
    <div style="width:90%;">

        <div class="add-page-wrapper">
            <a href="<%= request.getContextPath() %>/addPage.jsp?scrapbookId=<%= scrapbookId %>" 
               class="add-page-btn">
                 Create Beautiful Memory
            </a>
        </div>

        <div class="page-grid">

<%
    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM page WHERE scrapbook_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, scrapbookId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            int pageId = rs.getInt("page_id");
            String content = rs.getString("content");
            String imagePath = rs.getString("image_path");
            String videoPath = rs.getString("video_path");

            if (imagePath == null) imagePath = "";
            if (videoPath == null) videoPath = "";
%>

            <div class="page-card">

                <p><%= content %></p>

                <% if (!imagePath.trim().equals("")) { %>
                    <img src="<%= request.getContextPath() + "/" + imagePath %>" alt="Page Image">
                <% } %>

                <% if (!videoPath.trim().equals("")) { %>
                    <video controls>
                        <source src="<%= request.getContextPath() + "/" + videoPath %>" type="video/mp4">
                    </video>
                <% } %>

                <div class="action-buttons">

                    <a href="<%= request.getContextPath() %>/editPage.jsp?pageId=<%= pageId %>&scrapbookId=<%= scrapbookId %>" 
                       class="btn-edit">
                         Edit
                    </a>

                    <a href="<%= request.getContextPath() %>/deletePage?pageId=<%= pageId %>&scrapbookId=<%= scrapbookId %>" 
                       class="btn-delete"
                       onclick="return confirm('Delete this page?');">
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
