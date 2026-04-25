<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>

<%
if (session.getAttribute("email") == null) {
    response.sendRedirect("login.jsp");
}

// ✅ Unified message handling
String msg = request.getParameter("msg");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>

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
    display: flex;
    flex-direction: column;
    justify-content: space-between;
}

.sidebar-top h2 {
    margin-bottom: 40px;
}

.sidebar a {
    display: block;
    margin: 15px 0;
    color: white;
    text-decoration: none;
    opacity: 0.85;
}

.sidebar a:hover {
    opacity: 1;
}

.sidebar a.active {
    font-weight: bold;
    opacity: 1;
}

/* Bottom */
.sidebar-bottom button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 10px;
    background: white;
    color: #7b2ff7;
    font-weight: 600;
    cursor: pointer;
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
    padding: 10px 15px;
    width: 300px;
    border-radius: 20px;
    border: none;
    background: #eee;
}

.profile {
    font-weight: 600;
}

/* Banner */
.banner {
    margin-top: 25px;
    background: linear-gradient(135deg, #7b2ff7, #9f44d3);
    color: white;
    padding: 30px;
    border-radius: 20px;
}

/* Cards */
.cards {
    display: flex;
    gap: 20px;
    margin-top: 25px;
}

.card {
    flex: 1;
    padding: 20px;
    background: white;
    border-radius: 15px;
    text-align: center;
    box-shadow: 0 5px 15px rgba(0,0,0,0.08);
}

/* Courses */
.courses {
    margin-top: 30px;
    display: flex;
    gap: 20px;
}

.course {
    flex: 1;
    padding: 20px;
    border-radius: 15px;
    background: linear-gradient(135deg, #d8b4fe, #c084fc);
    color: white;
}

/* Right panel */
.right {
    width: 260px;
    padding: 30px;
}

.notice {
    background: white;
    padding: 15px;
    border-radius: 15px;
    margin-top: 15px;
    box-shadow: 0 5px 10px rgba(0,0,0,0.05);
}

/* Messages */
.msg {
    padding: 10px;
    margin: 15px 0;
    border-radius: 8px;
    font-weight: 500;
}

.success { background: #d4edda; color: #155724; }
.error { background: #f8d7da; color: #721c24; }

/* Button */
.start-btn {
    margin-top: 20px;
    padding: 12px 25px;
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

    <!-- Sidebar -->
    <div class="sidebar">

        <div class="sidebar-top">
            <h2>🎓 ERP</h2>

            <a href="studentDashboard.jsp" class="active">Dashboard</a>
            <a href="viewInternships">Internships</a>
            <a href="myApplications">Applications</a>
            <a href="startExam">Exams</a>
            <a href="result.jsp">Results</a>
            <a href="profile.jsp">Profile</a>
            <a href="logout">Logout</a>
        </div>

        <div class="sidebar-bottom">
            <form action="requestAdmin" method="post">
                <button type="submit">Request Admin Role</button>
            </form>
        </div>

    </div>

    <!-- Main -->
    <div class="main">

        <!-- Messages -->
        <%
        if (msg != null) {

            if ("requested".equals(msg)) {
        %>
            <div class="msg success">Request sent successfully!</div>
        <%
            } else if ("already".equals(msg)) {
        %>
            <div class="msg error">You already requested!</div>
        <%
            } else if ("alreadyAttempted".equals(msg)) {
        %>
            <div class="msg error">You have already attempted this exam.</div>
        <%
            } else if ("alreadySubmitted".equals(msg)) {
        %>
            <div class="msg error">Exam already submitted.</div>
        <%
            } else if ("sessionExpired".equals(msg)) {
        %>
            <div class="msg error">Session expired. Please try again.</div>
        <%
            }
        }
        %>

        <!-- Topbar -->
        <div class="topbar">
            <input type="text" class="search" placeholder="Search...">
            <div class="profile">
                <%= session.getAttribute("email") %>
            </div>
        </div>

        <!-- Banner -->
        <div class="banner">
            <h2>Welcome back!</h2>
            <p>Stay updated with your student portal</p>
        </div>

        <!-- Cards -->
        <div class="cards">
            <div class="card">
                <h3>3</h3>
                <p>Internships Applied</p>
            </div>

            <div class="card">
                <h3>1</h3>
                <p>Shortlisted</p>
            </div>

            <div class="card">
                <h3>2</h3>
                <p>Exams Completed</p>
            </div>
        </div>

        <!-- Start Exam Button -->
        <a href="startExam">
            <button class="start-btn">Start Exam</button>
        </a>

        <!-- Courses -->
        <div class="courses">
            <div class="course">
                <h3>Java Programming</h3>
                <button style="margin-top:10px; padding:10px; border:none; border-radius:8px;">View</button>
            </div>

            <div class="course">
                <h3>Database Systems</h3>
                <button style="margin-top:10px; padding:10px; border:none; border-radius:8px;">View</button>
            </div>
        </div>

    </div>

    <!-- Right Panel -->
    <div class="right">
        <h3>Notices</h3>

        <div class="notice">Exam scheduled next week</div>
        <div class="notice">Internship applications open</div>
    </div>

</div>

</body>
</html>