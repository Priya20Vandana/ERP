<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
<title>Add Company</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

<style>
body {
    font-family: 'Poppins', sans-serif;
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

input {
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
    <h2>Add Company</h2>

    <div class="form-box">
        <form action="addCompany" method="post">
            <input type="text" name="company_name" placeholder="Company Name" required>
            <input type="text" name="location" placeholder="Location" required>
            <input type="number" step="0.01" name="cgpa" placeholder="Eligibility CGPA" required>

            <button type="submit">Add Company</button>
        </form>
    </div>
</div>

<script>
let msg = "<%= request.getParameter("msg") %>";

if (msg === "success") {
    alert("Company added successfully!");
}
</script>
</body>
</html>