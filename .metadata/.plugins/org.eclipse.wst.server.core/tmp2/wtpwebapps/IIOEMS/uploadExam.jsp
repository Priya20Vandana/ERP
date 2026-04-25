<%@ page contentType="text/html; charset=UTF-8"%>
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
<title>Create Exam</title>

<style>
body {
    font-family: Poppins;
    background: #f4f5f7;
    padding: 30px;
}

.container {
    background: white;
    padding: 30px;
    border-radius: 15px;
}

input, textarea {
    width: 100%;
    padding: 10px;
    margin: 8px 0;
    border-radius: 8px;
    border: 1px solid #ccc;
}

button {
    padding: 10px 20px;
    background: #7b2ff7;
    color: white;
    border: none;
    border-radius: 8px;
    cursor: pointer;
}

.question {
    background: #f1f1f1;
    padding: 15px;
    margin-top: 15px;
    border-radius: 10px;
}
</style>

<script>

let questionCount = 0;

function addQuestion() {

    questionCount++;

    let container = document.getElementById("questions");

    let html = `
    <div class="question">

        <h4>Question ${questionCount}</h4>

        <textarea placeholder="Question" class="qText"></textarea>

        <input placeholder="Option 1" class="opt">
        <input placeholder="Option 2" class="opt">
        <input placeholder="Option 3" class="opt">
        <input placeholder="Option 4" class="opt">

        Correct Option (1-4):
        <input type="number" class="correct" min="1" max="4">

    </div>
    `;

    container.innerHTML += html;
}

function submitExam() {

    let exam = {
        exam_name: document.getElementById("name").value,
        duration: parseInt(document.getElementById("duration").value),
        start_time: document.getElementById("start").value,
        end_time: document.getElementById("end").value,
        total_marks: 0
    };

    let questions = [];

    let qDivs = document.getElementsByClassName("question");

    for (let div of qDivs) {

        let qText = div.querySelector(".qText").value;

        let opts = div.querySelectorAll(".opt");
        let correct = div.querySelector(".correct").value;

        let options = [];

        for (let i = 0; i < opts.length; i++) {
            options.push({
                text: opts[i].value,
                is_correct: (i + 1) == correct
            });
        }

        questions.push({
            question_text: qText,
            marks: 1,
            options: options
        });
    }

    exam.total_marks = questions.length;

    let finalJSON = {
        exam: exam,
        questions: questions
    };

    document.getElementById("examData").value = JSON.stringify(finalJSON);

    document.getElementById("form").submit();
}

</script>

</head>

<body>

<div class="container">

<h2>Create Exam</h2>

<!-- Exam Info -->
<input id="name" placeholder="Exam Name">
<input id="duration" placeholder="Duration (minutes)">
<input type="datetime-local" id="start">
<input type="datetime-local" id="end">

<h3>Questions</h3>

<div id="questions"></div>

<br>

<button type="button" onclick="addQuestion()">+ Add Question</button>

<br><br>

<form id="form" action="uploadExam" method="post">
    <input type="hidden" name="examData" id="examData">
</form>

<button onclick="submitExam()">Submit Exam</button>

</div>

</body>
</html>