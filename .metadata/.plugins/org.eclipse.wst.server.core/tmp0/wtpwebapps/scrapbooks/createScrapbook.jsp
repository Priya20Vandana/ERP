<%@ page language="java" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Create Scrapbook</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" href="css/dashboard.css">

    <style>

        .form-card {
            width: 650px;   /* Expanded width */
            padding: 40px;
        }

        .form-card h2 {
            margin-bottom: 25px;
            color: #957C62;
        }

        .form-group {
            margin-bottom: 20px;
            text-align: left;
        }

        .form-group label {
            font-weight: 600;
            color: #957C62;
            display: block;
            margin-bottom: 6px;
        }

        .form-group input,
        .form-group textarea {
            width: 100%;
            padding: 12px;
            border-radius: 10px;
            border: 1px solid #957C62;
            font-size: 14px;
        }

        .form-group textarea {
            height: 120px;
            resize: none;
        }

        .file-input {
            background: #E2B59A;
            padding: 10px;
            border-radius: 10px;
        }

        .btn-create {
            margin-top: 15px;
            background: #B77466;
            color: white;
            border: none;
            padding: 12px 25px;
            border-radius: 25px;
            cursor: pointer;
            transition: 0.3s;
            font-weight: bold;
        }

        .btn-create:hover {
            background: #957C62;
            transform: scale(1.05);
        }

    </style>
</head>

<body>

<div class="navbar">
    <h2>Create Scrapbook</h2>
    <a href="dashboard.jsp">Back</a>
</div>

<div class="container">
    <div class="card form-card">

        <h2>New Scrapbook</h2>

        <form action="<%= request.getContextPath() %>/createScrapbook"
              method="post"
              enctype="multipart/form-data">

            <div class="form-group">
                <label>Title</label>
                <input type="text" name="title" placeholder="Enter scrapbook title" required>
            </div>

            <div class="form-group">
                <label>Description</label>
                <textarea name="description" placeholder="Enter scrapbook description"></textarea>
            </div>

            <div class="form-group">
                <label>Upload Image</label>
                <input type="file" name="image" class="file-input" accept="image/*" required>
            </div>

            <button type="submit" class="btn-create">
                Create Scrapbook
            </button>

        </form>

    </div>
</div>

</body>
</html>
