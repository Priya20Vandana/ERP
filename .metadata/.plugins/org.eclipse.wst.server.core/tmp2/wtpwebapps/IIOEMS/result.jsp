<%@ page contentType="text/html; charset=UTF-8"%>

<%
String score = request.getParameter("score");

if (score == null) {
    score = "0";
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Exam Result</title>

<style>
body {
    font-family: Poppins;
    background: #f4f5f7;
    text-align: center;
}

.card {
    background: white;
    padding: 40px;
    margin: 100px auto;
    width: 300px;
    border-radius: 15px;
}

.score {
    font-size: 40px;
    color: #28a745;
    margin: 20px 0;
}

button {
    padding: 10px 20px;
    background: #7b2ff7;
    color: white;
    border: none;
    border-radius: 8px;
    cursor: pointer;
}
</style>
</head>

<body>

<div class="card">
    <h2>Exam Completed 🎉</h2>

    <div class="score">
        <%= score %>
    </div>

    <p>Your Score</p>

    <a href="studentDashboard.jsp">
        <button>Go to Dashboard</button>
    </a>
</div>

</body>
</html>