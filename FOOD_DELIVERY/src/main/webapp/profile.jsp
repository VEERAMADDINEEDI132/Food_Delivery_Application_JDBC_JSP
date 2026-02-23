<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.model.User" %>

<%
    User user = (User) session.getAttribute("loggedUser");
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>
body {
    margin: 0;
    font-family: 'Segoe UI', sans-serif;
    background-color: #f2f2f2;
}

.navbar {
    background-color: #fc8019;
    padding: 15px;
    color: white;
    font-size: 20px;
    font-weight: bold;
}

.profile-container {
    max-width: 500px;
    margin: 40px auto;
    background: white;
    border-radius: 12px;
    padding: 25px;
    box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.profile-header {
    text-align: center;
    margin-bottom: 20px;
}

.avatar {
    width: 90px;
    height: 90px;
    border-radius: 50%;
    background-color: #fc8019;
    color: white;
    font-size: 36px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: auto;
}

.profile-header h2 {
    margin: 10px 0 5px;
}

.role-badge {
    display: inline-block;
    background: #ffe5d0;
    color: #fc8019;
    padding: 5px 10px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: bold;
}

.info {
    margin: 15px 0;
    font-size: 16px;
    border-bottom: 1px solid #eee;
    padding-bottom: 10px;
}

.btn {
    display: block;
    width: 100%;
    padding: 12px;
    margin-top: 12px;
    text-align: center;
    text-decoration: none;
    border-radius: 8px;
    font-weight: bold;
    transition: 0.3s;
    color: white;
}

.home-btn {
    background-color: #4CAF50;
}

.logout-btn {
    background-color: #f44336;
}

.edit-btn {
    background-color: #2196F3;
}

.btn:hover {
    opacity: 0.85;
}

.guest-message {
    text-align: center;
    padding: 40px;
}
</style>
</head>

<body>

<div class="navbar">
    🍽 FoodieExpress
</div>

<%
    if(user != null){
%>

<div class="profile-container">

    <div class="profile-header">
        <div class="avatar">
            <%= (user.getUserName() != null && !user.getUserName().isEmpty()) 
                ? user.getUserName().substring(0,1).toUpperCase() 
                : "U" %>
        </div>

        <h2>
            <%= user.getUserName() != null ? user.getUserName() : "User" %>
        </h2>

        <span class="role-badge">
            <%= user.getRole() != null ? user.getRole() : "USER" %>
        </span>
    </div>

    <div class="info">
        <strong>Email:</strong>
        <%= user.getEmail() != null ? user.getEmail() : "Not Provided" %>
    </div>

    <div class="info">
        <strong>Phone:</strong>
        <%= user.getPhoneNumber() != null ? user.getPhoneNumber() : "Not Provided" %>
    </div>

    <!-- FIXED HOME BUTTON -->
    <a href="<%= contextPath %>/restaurant" class="btn home-btn">
        🏠 Home
    </a>

    <!-- Logout Button -->
    <a href="<%= contextPath %>/logout" class="btn logout-btn">
        🚪 Logout
    </a>

</div>

<%
    } else {
%>

<div class="profile-container guest-message">
    <h2>👤 Guest User</h2>
    <p>Please register or login to view your profile.</p>

    <a href="<%= contextPath %>/register.jsp" class="btn edit-btn">
        Register
    </a>
</div>

<%
    }
%>

</body>
</html>