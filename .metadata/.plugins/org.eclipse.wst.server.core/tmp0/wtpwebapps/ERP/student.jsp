<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<%
    String user = (String) session.getAttribute("username");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/dashboard.css">
</head>

<body>

<div class="layout">

    <!-- SIDEBAR -->
    <div class="sidebar">
        <h2>Eduhouse</h2>

        <div class="menu">
            <p class="active">Overview</p>
            <p>E-Book</p>
            <p>My Courses</p>
            <p>Purchase Course</p>
            <p>Completed Courses</p>
            <p>Community</p>
        </div>

        <div class="settings">
            <p>Profile</p>
            <p>Settings</p>
            <a href="LogoutServlet">Logout</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main">

        <!-- TOPBAR -->
        <div class="topbar">
            <input type="text" placeholder="Search here">
            <div class="profile">👤</div>
        </div>

        <!-- WELCOME -->
        <h2>Welcome, <%= user %> 👋</h2>

        <!-- COURSE SECTION -->
        <h3>Course in Progress</h3>

        <div class="courses">

            <div class="course-card purple">
                <h4>App Design</h4>
                <p>Learn App design from our expert trainer</p>
                <div class="progress">
                    <div style="width:20%"></div>
                </div>
                <span>20%</span>
            </div>

            <div class="course-card orange">
                <h4>Web Design</h4>
                <p>Learn Web design from our expert trainer</p>
                <div class="progress">
                    <div style="width:80%"></div>
                </div>
                <span>80%</span>
            </div>

            <div class="course-card blue">
                <h4>Dashboard</h4>
                <p>Learn Typography from our expert trainer</p>
                <div class="progress">
                    <div style="width:50%"></div>
                </div>
                <span>50%</span>
            </div>

        </div>

        <!-- BOTTOM SECTION -->
        <div class="bottom">

            <!-- CATEGORIES -->
            <div class="categories">
                <h3>Popular Categories</h3>
                <p>UI/UX Design</p>
                <p>Marketing</p>
                <p>Development</p>
                <p>Business</p>
            </div>

            <!-- MENTORS -->
            <div class="mentors">
                <h3>Top Mentors</h3>

                <div class="mentor">
                    <span>Shine Smith</span>
                    <button>Follow</button>
                </div>

                <div class="mentor">
                    <span>Mikel</span>
                    <button>Follow</button>
                </div>

                <div class="mentor">
                    <span>Tohid Golakar</span>
                    <button>Follow</button>
                </div>

                <div class="mentor">
                    <span>Md Sakib</span>
                    <button>Follow</button>
                </div>

            </div>

        </div>

    </div>

    <!-- RIGHT PANEL -->
    <div class="right">
        <p>You have 5 days left on your subscription</p>
        <button>Upgrade to Pro</button>
    </div>

</div>

</body>
</html>