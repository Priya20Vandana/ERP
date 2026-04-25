<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*" %>

<%
List<Map<String, Object>> list =
    (List<Map<String, Object>>) request.getAttribute("questions");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Exam</title>

<style>
body {
    font-family: Poppins;
    background: #f4f5f7;
}

.container {
    padding: 30px;
}

.card {
    background: white;
    padding: 20px;
    margin-bottom: 15px;
    border-radius: 12px;
}

.timer {
    font-size: 20px;
    color: red;
    margin-bottom: 20px;
}
</style>
</head>

<body>

<div class="container">

<h2>Exam</h2>

<div id="timer" class="timer"></div>

<form action="submitExam" method="post" id="examForm">

<%
if (list != null && !list.isEmpty()) {

    int i = 1;

    for (Map<String, Object> q : list) {
%>

<div class="card">
    <p><b>Q<%= i++ %>. <%= q.get("text") %></b></p>

<%
List<Map<String, Object>> opts =
    (List<Map<String, Object>>) q.get("options");

for (Map<String, Object> o : opts) {
%>

<input type="radio"
       name="q<%= q.get("id") %>"
       value="<%= o.get("id") %>">
<%= o.get("text") %><br>

<%
}
%>
</div>

<%
    }

} else {
%>
    <p>No questions available.</p>
<%
}
%>

<button type="submit">Submit Exam</button>

</form>

</div>

<!-- TIMER SCRIPT -->
<script>
let timeLeft = 300;

let timer = setInterval(() => {

    let min = Math.floor(timeLeft / 60);
    let sec = timeLeft % 60;

    document.getElementById("timer").innerText =
        "Time Left: " + min + ":" + (sec < 10 ? "0" : "") + sec;

    timeLeft--;

    if (timeLeft < 0) {
        clearInterval(timer);
        alert("Time up! Auto submitting...");
        document.getElementById("examForm").submit();
    }

}, 1000);
</script>

<!-- PREVENT LEAVE -->
<script>
window.onbeforeunload = function() {
    return "You cannot leave the exam!";
};

// ✅ Disable warning on submit
document.getElementById("examForm").addEventListener("submit", function() {
    window.onbeforeunload = null;
});
</script>

</body>
</html>