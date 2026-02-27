<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
<center>
  <p style="color:red;background-color:yellow;font-style:italic;">
      <% Object error = request.getAttribute("loginError"); %>
      <%= (error == null) ? "" : error.toString() %>
  </p>
</center>
<form method="post" action="./LoginServlet">
    <table align="center" border="1" width="17%">
      <tr>
        <th>Email</th>
        <td><input type="text" name="email" value=""></td>
      </tr>
      <tr>
        <th>Pass</th>
        <td><input type="password" name="pass" value=""></td>
      </tr>
      <tr>
        <th><input type="submit" name="submit" value="Login"></th>
        <td><input type="reset" name="reset" value="Clear"></td>
      </tr>
    </table>
  </form>
  <p align="center"><!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f2f2;
        }
        .login-container {
            width: 350px;
            margin: 100px auto;
            background: #fff;
            padding: 20px 30px;
            border-radius: 10px;
            box-shadow: 0px 2px 8px rgba(0,0,0,0.2);
        }
        h2 {
            text-align: center;
        }
        input {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
        }
        button {
            width: 100%;
            padding: 10px;
            background: #007BFF;
            color: white;
            border: none;
            border-radius: 5px;
        }
        button:hover {
            background: #0056b3;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h2>User Login</h2>
        <form action="LoginServlet" method="post">
            <label>Email:</label>
            <input type="email" name="email" required>
            <label>Password:</label>
            <input type="password" name="pass" required>
            <button type="submit">Login</button>
        </form>
        <p style="text-align:center;">
            New user? <a href="Register.jsp">Register here</a>
        </p>
    </div>
</body>
</html>
  New User, <a href="register.html">SignUp</a></p>
</body>
</html>