<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*" %>

<%
List<Map<String, Object>> selected =
    (List<Map<String, Object>>) request.getAttribute("selectedStudents");

List<Map<String, Object>> counts =
    (List<Map<String, Object>>) request.getAttribute("applicationCounts");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reports</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

<style>
body {
    font-family: 'Poppins', sans-serif;
    background: #f4f5f7;
    padding: 30px;
}

h2 {
    margin-bottom: 20px;
}

.section {
    margin-bottom: 40px;
}

.card {
    background: white;
    padding: 20px;
    border-radius: 15px;
    box-shadow: 0 5px 15px rgba(0,0,0,0.08);
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 15px;
}

th {
    background: #7b2ff7;
    color: white;
    padding: 10px;
}

td {
    padding: 10px;
    border-bottom: 1px solid #ddd;
}

tr:hover {
    background: #f1f1f1;
}
</style>
</head>

<body>

<h2>📊 Reports Dashboard</h2>

<!-- Report 1 -->
<div class="section">
<div class="card">

<h3>Students Selected per Company</h3>

<table>
<tr>
    <th>Company</th>
    <th>Student</th>
</tr>

<%
if (selected != null && !selected.isEmpty()) {
    for (Map<String, Object> r : selected) {
%>
<tr>
    <td><%= r.get("company") %></td>
    <td><%= r.get("student") %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="2">No data available</td>
</tr>
<%
}
%>

</table>

</div>
</div>

<!-- Report 2 -->
<div class="section">
<div class="card">

<h3>Internship-wise Application Count</h3>

<table>
<tr>
    <th>Role</th>
    <th>Total Applications</th>
</tr>

<%
if (counts != null && !counts.isEmpty()) {
    for (Map<String, Object> r : counts) {
%>
<tr>
    <td><%= r.get("role") %></td>
    <td><%= r.get("count") %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="2">No data available</td>
</tr>
<%
}
%>

</table>

</div>
</div>

</body>
</html>