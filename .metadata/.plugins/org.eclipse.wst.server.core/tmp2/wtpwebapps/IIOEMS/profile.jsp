<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page session="true" %>

<%
if (session.getAttribute("email") == null) {
    response.sendRedirect("login.jsp");
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile</title>

<style>
body { font-family: Poppins; background:#f4f5f7; padding:30px; }
.container { background:white; padding:25px; border-radius:15px; width:400px; }
input { width:100%; padding:10px; margin:10px 0; }
button { padding:10px; background:#7b2ff7; color:white; border:none; border-radius:8px; }
</style>

</head>

<body>

<div class="container">

<h2>Student Profile</h2>

<form action="updateProfile" method="post">

<input type="text" name="course" placeholder="Course (BTech, MCA, etc)" required>

<input type="number" step="0.01" name="cgpa" placeholder="CGPA (0-10)" required>

<input type="text" name="phone" placeholder="Phone Number" required>

<button>Save Profile</button>

</form>

</div>

</body>
</html>