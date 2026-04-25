<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="addExam" method="post">

Exam Name: <input type="text" name="exam_name"><br><br>

Duration (minutes): <input type="number" name="duration"><br><br>

Start Time: <input type="datetime-local" name="start_time"><br><br>

End Time: <input type="datetime-local" name="end_time"><br><br>

Total Marks: <input type="number" name="total_marks"><br><br>

<button>Create Exam</button>

</form>

</body>
</html>