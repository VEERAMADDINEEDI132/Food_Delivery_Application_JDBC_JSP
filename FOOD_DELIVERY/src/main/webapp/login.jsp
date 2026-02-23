<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Food Delivery | Login</title>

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

    .login-box {
        background: #ffffff;
        width: 350px;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 15px 35px rgba(0,0,0,0.3);
        text-align: center;
    }

    .login-box h2 {
        margin-bottom: 10px;
        color: #ff6a00;
    }

    .login-box p {
        font-size: 14px;
        color: #777;
        margin-bottom: 25px;
    }

    .login-box input {
        width: 100%;
        padding: 12px;
        margin: 10px 0;
        border-radius: 8px;
        border: 1px solid #ccc;
        font-size: 15px;
    }

    .login-box input:focus {
        outline: none;
        border-color: #ff6a00;
    }

    .login-box button {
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

    .login-box button:hover {
        background: #e65c00;
    }

    .login-box .links {
        margin-top: 10px;
        font-size: 14px;
    }

    .login-box .links a {
        color: #ee0979;
        text-decoration: none;
    }

    .login-box .links a:hover {
        text-decoration: underline;
    }

    .error {
        color: red;
        font-size: 13px;
        margin-bottom: 10px;
    }

    /* 🍔 Food Image Styling */
    .food-img {
        width: 60px;
        margin: 15px auto 5px;
        display: block;
        transition: transform 0.3s ease;
    }

    .food-img:hover {
        transform: scale(1.1);
    }

</style>
</head>

<body>

<div class="login-box">
<img src="https://cdn-icons-png.flaticon.com/512/3075/3075977.png"
         alt="Food Icon"
         class="food-img">
    <h2>🍕 Food Delivery</h2>
    <p>Login to order your favorite food</p>

    <%
        String error = request.getParameter("error");
        if (error != null) {
    %>
        <div class="error"><%= error %></div>
    <%
        }
    %>

    <form action="login" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>

   
    

    <div class="links">
        <p>New user? <a href="register.jsp">Create account</a></p>
    </div>

</div>

</body>
</html>
