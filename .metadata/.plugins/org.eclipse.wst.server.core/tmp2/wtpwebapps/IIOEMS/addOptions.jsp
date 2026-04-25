<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="addOption" method="post">

Question ID: <input type="number" name="question_id"><br><br>

<input name="opt1" placeholder="Option 1"><br>
<input name="opt2" placeholder="Option 2"><br>
<input name="opt3" placeholder="Option 3"><br>
<input name="opt4" placeholder="Option 4"><br><br>

Correct Option (1-4): <input type="number" name="correct"><br><br>

<button>Add Options</button>

</form>
</body>
</html>