<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Food Delivery | Register</title>

<style>
    body {
        margin: 0;
        height: 100vh;
        font-family: 'Segoe UI', Arial, sans-serif;
        background: linear-gradient(135deg, #ff6a00, #ee0979);
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .register-box {
        background: #ffffff;
        width: 380px;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 15px 35px rgba(0,0,0,0.3);
        text-align: center;
    }

    .register-box h2 {
        margin-bottom: 10px;
        color: #ff6a00;
    }

    .register-box p {
        font-size: 14px;
        color: #777;
        margin-bottom: 25px;
    }

    .register-box input {
        width: 100%;
        padding: 12px;
        margin: 8px 0;
        border-radius: 8px;
        border: 1px solid #ccc;
        font-size: 15px;
    }

    .register-box input:focus {
        outline: none;
        border-color: #ff6a00;
    }

    .register-box button {
        width: 100%;
        padding: 12px;
        margin-top: 15px;
        background: #ff6a00;
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: 0.3s;
    }

    .register-box button:hover {
        background: #e65c00;
    }

    .register-box .links {
        margin-top: 15px;
        font-size: 14px;
    }

    .register-box .links a {
        color: #ee0979;
        text-decoration: none;
    }

    .register-box .links a:hover {
        text-decoration: underline;
    }

    .error {
        color: red;
        font-size: 13px;
        margin-bottom: 10px;
    }

    .success {
        color: green;
        font-size: 13px;
        margin-bottom: 10px;
    }
</style>
</head>

<body>

<div class="register-box">
    <h2>🍔 Food Delivery</h2>
    <p>Create your account</p>

    <%
        String error = request.getParameter("error");
        String success = request.getParameter("success");
        if (error != null) {
    %>
        <div class="error"><%= error %></div>
    <%
        } else if (success != null) {
    %>
        <div class="success"><%= success %></div>
    <%
        }
    %>

    <form action="register" method="post">
        <input type="text" name="fullname" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email Address" required>
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
        <button type="submit">Register</button>
    </form>

    <div class="links">
        <p>Already have an account? <a href="login.jsp">Login</a></p>
    </div>
</div>

</body>
</html>
