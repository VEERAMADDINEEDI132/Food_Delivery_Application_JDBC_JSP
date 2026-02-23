<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, com.tap.model.Restaurant, com.tap.model.User" %>

<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodieExpress | Restaurants</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Segoe UI', sans-serif;
    background: linear-gradient(135deg, #ff9a9e, #fad0c4);
    min-height: 100vh;
}

nav {
    background: linear-gradient(90deg, #ff416c, #ff4b2b);
    padding: 15px 40px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

nav .logo {
    color: white;
    font-size: 22px;
    font-weight: bold;
}

nav .location {
    color: white;
}

nav ul {
    list-style: none;
    display: flex;
    gap: 20px;
}

nav ul li a {
    text-decoration: none;
    color: white;
    font-weight: 500;
}

.title {
    font-size: 28px;
    font-weight: bold;
    margin: 30px 40px;
    color: #333;
}

.restaurant-container {
    max-width: 1200px;
    margin: auto;
    padding: 0 40px 60px;
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 30px;
}

.card {
    background: rgba(255, 255, 255, 0.9);
    border-radius: 20px;
    overflow: hidden;
    box-shadow: 0 8px 25px rgba(0,0,0,0.15);
    transition: 0.3s;
}

.card:hover {
    transform: translateY(-8px);
}

.card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
}

.card-content {
    padding: 18px;
}

.card-content h3 {
    color: #d32f2f;
    margin-bottom: 8px;
}

.area, .cuisine, .details {
    font-size: 14px;
    margin-bottom: 6px;
    color: #444;
}

@media (max-width: 992px) {
    .restaurant-container {
        grid-template-columns: repeat(2, 1fr);
    }
}

@media (max-width: 600px) {
    .restaurant-container {
        grid-template-columns: 1fr;
    }
}
</style>
</head>

<body>

<nav>
    <div class="logo">🍽️ FoodieExpress</div>

    <div class="location">
        📍 Deliver to: <strong>Bengaluru, 560068</strong>
    </div>

    <ul>
        <!-- FIXED HOME LINK -->
        <li><a href="<%= contextPath %>/restaurant">Home</a></li>

        <% if (loggedUser == null) { %>
            <li><a href="<%= contextPath %>/login.jsp">Login</a></li>
            <li><a href="<%= contextPath %>/register.jsp">Register</a></li>
        <% } else { %>
            <li><a href="<%= contextPath %>/profile.jsp">👤 <%= loggedUser.getUserName() %></a></li>
            <li><a href="<%= contextPath %>/logout">Logout</a></li>
        <% } %>

        <li><a href="<%= contextPath %>/cart.jsp">Cart</a></li>
    </ul>
</nav>

<div class="title">Top Restaurants Near You</div>

<div class="restaurant-container">

<%
    List<Restaurant> allRestaurant =
        (List<Restaurant>) request.getAttribute("allRestaurant");

    if (allRestaurant != null && !allRestaurant.isEmpty()) {

        for (Restaurant restaurant : allRestaurant) {
%>

    <div class="card">
        <!-- FIXED MENU LINK -->
        <a href="<%= contextPath %>/menu?restaurantId=<%= restaurant.getRestaurantId() %>">
            <img src="<%= restaurant.getImageUrl() %>"
                 alt="<%= restaurant.getRestaurantName() %>">
        </a>

        <div class="card-content">
            <h3><%= restaurant.getRestaurantName() %></h3>
            <p class="area"><%= restaurant.getAddress() %></p>
            <p class="cuisine">Cuisine: <%= restaurant.getCuisineType() %></p>
            <p class="details">
                ETA: <%= restaurant.getEta() %> mins |
                Rating: <%= restaurant.getRating() %> ⭐
            </p>
        </div>
    </div>

<%
        }
    } else {
%>
    <p style="margin:40px;">No restaurants available.</p>
<%
    }
%>

</div>

</body>
</html>