<%@ page language="java" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession(false);

    // If not logged in → redirect
    if (sessionObj == null || sessionObj.getAttribute("username") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    String username = (String) sessionObj.getAttribute("username");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard | Scrapbook</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/dashboard.css">
</head>

<body>

    <!-- Navbar -->
    <div class="navbar">
        <h2>ScrapBook.</h2>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>

    <!-- Main Container -->
    <div class="container">

        <div class="card">

            <!-- Profile Circle -->
            <div class="profile">
                <%= username.substring(0,1).toUpperCase() %>
            </div>

            <h1>Welcome! <%= username %> </h1>
            <p>Manage your scrapbooks and tasks below</p>

            <!-- Feature Buttons -->
            <div class="feature-buttons">

                <a href="<%= request.getContextPath() %>/createScrapbook.jsp" class="btn">
                     Create Scrapbook
                </a>

                <a href="<%= request.getContextPath() %>/viewScrapbooks.jsp" class="btn">
                    View Scrapbooks
                </a>

                <a href="<%= request.getContextPath() %>/todo.jsp" class="btn">
                     Add To-Do List
                </a>

            </div>

        </div>

    </div>

    <div class="footer">
        Scrapbook | Designed by Priya Vandana
    </div>

</body>
</html>
