<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*" %>

<%
List<Map<String, Object>> list =
    (List<Map<String, Object>>) request.getAttribute("internships");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Internships</title>

<style>
body {
    font-family: Poppins;
    background: #f4f5f7;
}
.container { padding: 30px; }
.card {
    background: white;
    padding: 20px;
    margin-bottom: 15px;
    border-radius: 12px;
}
button {
    padding: 10px;
    background: #7b2ff7;
    color: white;
    border: none;
    border-radius: 8px;
}
</style>
</head>

<body>

<div class="container">
<h2>Available Internships</h2>

<%
if (list != null && !list.isEmpty()) {
    for (Map<String, Object> i : list) {
%>

<div class="card">
    <h3><%= i.get("company") %></h3>
    <p>Role: <%= i.get("role") %></p>
    <p>Stipend: ₹<%= i.get("stipend") %></p>

    <form action="applyInternship" method="post">
        <input type="hidden" name="internship_id" value="<%= i.get("id") %>">
        <button type="submit">Apply</button>
    </form>
</div>

<%
    }
} else {
%>
    <p>No internships available for your CGPA.</p>
<%
}
%>

</div>

<script>
let msg = "<%= request.getParameter("msg") %>";
if (msg === "applied") alert("Applied successfully!");
if (msg === "already") alert("Already applied!");
</script>

</body>
</html>