<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.sql.*" %>
<%@ page import="scrapbooks.DBConnection" %>

<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    int userId = (int) session.getAttribute("userId");
    LocalDate today = LocalDate.now();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Daily Intentions</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@500;700&family=Inter:wght@300;400;500&display=swap" rel="stylesheet">

<style>

body {
    margin: 0;
    font-family: 'Inter', sans-serif;
    background: #E2CBA7;
    color: #957C62;
}

.main {
    padding: 60px 80px;
}

h1 {
    font-family: 'Playfair Display', serif;
    font-size: 48px;
    color: #B77466;
    margin-bottom: 10px;
}

.subtitle {
    font-style: italic;
    margin-bottom: 50px;
}

.task-card {
    background: linear-gradient(135deg, rgba(183,116,102,0.2), rgba(149,124,98,0.2));
    backdrop-filter: blur(20px);
    padding: 50px;
    border-radius: 30px;
    box-shadow: 0 20px 40px rgba(0,0,0,0.15);
}

.task-layout {
    display: grid;
    grid-template-columns: 1fr 1.4fr;
    gap: 50px;
}

/* LEFT */
.task-form-section h3 {
    margin-bottom: 25px;
    color: #B77466;
}

.task-form input {
    width: 100%;
    padding: 14px 18px;
    border-radius: 30px;
    border: none;
    margin-bottom: 18px;
    font-size: 15px;
    background: #fff;
    outline: none;
}

.task-form button {
    background: #B77466;
    color: white;
    border: none;
    padding: 12px 30px;
    border-radius: 30px;
    cursor: pointer;
    transition: 0.3s ease;
}

.task-form button:hover {
    background: #957C62;
}

/* RIGHT */
.task-list-section h3 {
    margin-bottom: 25px;
    color: #B77466;
}

.task-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    background: rgba(255,255,255,0.35);
    padding: 14px 20px;
    border-radius: 30px;
    margin-bottom: 18px;
    transition: 0.3s ease;
}

.task-item:hover {
    transform: translateY(-2px);
}

.task-left {
    display: flex;
    align-items: center;
    gap: 15px;
}

.task-left input {
    accent-color: #B77466;
    width: 18px;
    height: 18px;
}

.task-text {
    display: flex;
    flex-direction: column;
}

.task-text span {
    font-size: 16px;
}

.due-date {
    font-size: 12px;
    opacity: 0.6;
    margin-top: 4px;
}

.completed {
    text-decoration: line-through;
    opacity: 0.5;
}

.delete-btn {
    color: #B77466;
    text-decoration: none;
    font-size: 18px;
    font-weight: bold;
    transition: 0.3s ease;
}

.delete-btn:hover {
    color: #957C62;
    transform: scale(1.1);
}

</style>
</head>

<body>

<div class="main">

<h1>My Daily Intentions</h1>
<div class="subtitle">
    Today is <%= today %> — A beautiful day to create.
</div>

<div class="task-card">

<%
    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM task WHERE user_id=? ORDER BY due_date ASC";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();
%>

<div class="task-layout">

    <!-- LEFT COLUMN -->
    <div class="task-form-section">
        <h3>Add New Intention</h3>

        <form action="<%= request.getContextPath() %>/addTask" method="post" class="task-form">
            <input type="text" name="task_title" placeholder="I need to..." required>
            <input type="date" name="due_date" required>
            <button type="submit">Add Task</button>
        </form>
    </div>

    <!-- RIGHT COLUMN -->
    <div class="task-list-section">
        <h3>Today's Tasks</h3>

        <%
            while (rs.next()) {
                int taskId = rs.getInt("task_id");
                String taskTitle = rs.getString("task_title");
                String status = rs.getString("status");
                Date dueDate = rs.getDate("due_date");
                boolean isDone = status.equals("Completed");
        %>

        <div class="task-item">

            <div class="task-left">

                <input type="checkbox"
                    <%= isDone ? "checked" : "" %>
                    onclick="window.location.href='<%= request.getContextPath() %>/toggleTask?taskId=<%= taskId %>&status=<%= isDone ? "Pending" : "Completed" %>'">

                <div class="task-text">
                    <span class="<%= isDone ? "completed" : "" %>">
                        <%= taskTitle %>
                    </span>

                    <div class="due-date">
                        Due: <%= new java.text.SimpleDateFormat("dd MMM yyyy").format(dueDate) %>
                    </div>
                </div>

            </div>

            <a href="<%= request.getContextPath() %>/deleteTask?taskId=<%= taskId %>"
               class="delete-btn">✕</a>

        </div>

        <%
            }
        %>

    </div>

</div>

<%
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

</div>

</div>

</body>
</html>
