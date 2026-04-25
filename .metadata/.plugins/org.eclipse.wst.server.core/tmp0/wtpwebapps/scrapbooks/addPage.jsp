<%
    int scrapbookId = Integer.parseInt(request.getParameter("scrapbookId"));
%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Page</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" href="css/dashboard.css">

    <style>
        body {
            background: linear-gradient(135deg, #B77466, #957C62);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .page-card {
            background: #FFE1AF;
            padding: 40px;
            border-radius: 20px;
            width: 600px;
            box-shadow: 0 15px 30px rgba(0,0,0,0.3);
        }

        .page-card h2 {
            text-align: center;
            margin-bottom: 30px;
            color: #957C62;
        }

        textarea {
            width: 100%;
            padding: 15px;
            border-radius: 10px;
            border: 2px solid #E2B59A;
            resize: none;
            font-size: 15px;
            margin-bottom: 20px;
        }

        .upload-section {
            margin-bottom: 20px;
        }

        input[type="file"] {
            margin-top: 10px;
        }

        .btn-submit {
            background: #B77466;
            color: white;
            padding: 12px 30px;
            border: none;
            border-radius: 25px;
            font-weight: bold;
            cursor: pointer;
            width: 100%;
            transition: 0.3s;
        }

        .btn-submit:hover {
            background: #957C62;
        }

        .back-link {
            text-align: center;
            display: block;
            margin-top: 20px;
            color: #957C62;
            text-decoration: none;
            font-weight: bold;
        }
    </style>
</head>

<body>

<div class="page-card">

    <h2> Add New Page</h2>

    <form action="<%= request.getContextPath() %>/addPage"
          method="post"
          enctype="multipart/form-data">

        <input type="hidden" name="scrapbookId" value="<%= scrapbookId %>">

        <textarea name="content" rows="5" placeholder="Write something beautiful..."></textarea>

        <div class="upload-section">
            <label><b>Upload Image (Optional)</b></label>
            <input type="file" name="image" accept="image/*">
        </div>

        <div class="upload-section">
            <label><b>Upload Video (Optional)</b></label>
            <input type="file" name="video" accept="video/*">
        </div>

        <button type="submit" class="btn-submit">
             Save Page
        </button>

    </form>

    <a href="<%= request.getContextPath() %>/viewPages.jsp?scrapbookId=<%= scrapbookId %>" 
       class="back-link">
       Back to Pages
    </a>

</div>

</body>
</html>
