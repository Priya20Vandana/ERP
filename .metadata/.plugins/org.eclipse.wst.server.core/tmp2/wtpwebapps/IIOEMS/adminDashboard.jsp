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
<title>Admin Dashboard</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Poppins', sans-serif;
    background: #f4f5f7;
}

/* Layout */
.container {
    display: flex;
}

/* Sidebar */
.sidebar {
    width: 230px;
    height: 100vh;
    background: linear-gradient(180deg, #7b2ff7, #9f44d3);
    padding: 30px 20px;
    color: white;
}

.sidebar h2 {
    margin-bottom: 40px;
}

.sidebar a {
    display: block;
    margin: 15px 0;
    color: white;
    text-decoration: none;
}

/* Main */
.main {
    flex: 1;
    padding: 30px;
}

/* Topbar */
.topbar {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.search {
    padding: 10px;
    border-radius: 20px;
    border: none;
}

.profile {
    font-weight: 600;
}

/* Cards */
.cards {
    display: flex;
    gap: 20px;
    margin-top: 25px;
}

.card {
    flex: 1;
    background: white;
    padding: 20px;
    border-radius: 15px;
    text-align: center;
}

</style>
</head>

<body>

<div class="container">

    <!-- Sidebar -->
    <div class="sidebar">
        <h2>🛠 Admin Panel</h2>

        <a href="adminDashboard.jsp">Dashboard</a>
		<a href="addCompany.jsp">Add Company</a>
		<a href="addInternship.jsp">Add Internship</a>
		<a href="uploadExam.jsp">Upload Exam</a>
		<a href="manageApplications">Applications</a>
		<a href="reports">Reports</a>
		<a href="logout">Logout</a>
    </div>

    <!-- Main -->
    <div class="main">

        <div class="topbar">
            <input type="text" class="search" placeholder="Search...">

            <div class="profile">
                <%= session.getAttribute("email") %>
            </div>
        </div>

        <h2 style="margin-top:20px;">Admin Dashboard</h2>

        <!-- Cards -->
        <div class="cards">
            <div class="card">
                <h3>10</h3>
                <p>Total Students</p>
            </div>

            <div class="card">
                <h3>5</h3>
                <p>Internships</p>
            </div>

            <div class="card">
                <h3>8</h3>
                <p>Applications</p>
            </div>
        </div>

    </div>

</div>

</body>
</html>