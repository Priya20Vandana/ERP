<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

 

  <!-- Diagonal background slabs -->
  <div class="bg-slab slab1"></div>
  <div class="bg-slab slab2"></div>

  <!-- Two cards side by side -->
  <div class="wrapper">

    <!-- LOGIN CARD -->
    <div class="container " id="login-card">
      <!-- SVG wavy top matching the jagged wave in the screenshot -->
      <div class="card-wave">
        <svg viewBox="0 0 300 80" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none">
          <defs>
            <linearGradient id="waveGrad1" x1="0%" y1="0%" x2="100%" y2="0%">
              <stop offset="0%" style="stop-color:#a78bfa"/>
              <stop offset="100%" style="stop-color:#c4b5fd"/>
            </linearGradient>
          </defs>
          <path d="M0,0 L300,0 L300,50 
                   Q270,70 240,50 
                   Q210,30 180,50 
                   Q150,70 120,50 
                   Q90,30 60,50 
                   Q30,70 0,50 Z" 
                fill="url(#waveGrad1)"/>
        </svg>
      </div>
      <div class="card-content">

        <h2>Hello there,<br>welcome back</h2>

        <form action="LoginServlet" method="post">
          <input type="text" name="email" placeholder="E-mail" required>
          <input type="password" name="password" placeholder="Password" required>
          <a href="#" class="forgot-link">Forgot your Password ?</a>
          <button type="submit">Sign In</button>
        </form>

        <p class="switch-text">New here ? <a href="#" onclick="showSignup(); return false;">Sign Up Instead</a></p>

      </div>
    </div>

    <!-- SIGNUP CARD -->
    <div class="container" id="signup-card">
      <div class="card-wave">
        <svg viewBox="0 0 300 80" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none">
          <defs>
            <linearGradient id="waveGrad2" x1="0%" y1="0%" x2="100%" y2="0%">
              <stop offset="0%" style="stop-color:#a78bfa"/>
              <stop offset="100%" style="stop-color:#c4b5fd"/>
            </linearGradient>
          </defs>
          <path d="M0,0 L300,0 L300,50 
                   Q270,70 240,50 
                   Q210,30 180,50 
                   Q150,70 120,50 
                   Q90,30 60,50 
                   Q30,70 0,50 Z" 
                fill="url(#waveGrad2)"/>
        </svg>
      </div>
      <div class="card-content">

        <h2>Get on Board</h2>

        <form action="RegisterServlet" method="post">
          <input type="text"     name="name"            placeholder="Name"             required>
          <input type="text"     name="email"           placeholder="E-mail"           required>
          <input type="password" name="password"        placeholder="Enter Password"   required>
          <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
          <select name="role" required>
    <option value="">Select Role</option>
    <option value="STUDENT">Student</option>
    <option value="ADMIN">Admin</option>
</select>
		
          <p class="terms-text">
            By creating an account, you agree to<br>the
            <a href="#">Terms and Use</a> and <a href="#">Privacy Policy</a>
          </p>
          

          <button type="submit">Sign Up</button>
        </form>

        <p class="switch-text"><a href="#" onclick="showLogin(); return false;">I am already a member</a></p>

      </div>
    </div>

  </div>

<script>
  function showSignup() {
    document.getElementById('login-card').classList.add('hidden');
    document.getElementById('signup-card').classList.remove('hidden');
  }
  function showLogin() {
    document.getElementById('signup-card').classList.add('hidden');
    document.getElementById('login-card').classList.remove('hidden');
  }
</script>

</body>
</html>
