<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Our Menu</title>
<link rel="stylesheet" href="menu.css">
</head>

<body>

<nav class="navbar">
    <div class="logo">
        🍽️ Our Menu
        <span class="divider"></span>
    </div>

    <ul class="nav-links">
        <li><a href="#">Home</a></li>
        <li><a href="#">Login</a></li>
        <li><a href="#">Profile</a></li>
        <li><a href="cart.jsp">Cart</a></li>
    </ul>
</nav>

<section class="grid">

<%
List<Menu> allMenusByRestaurant =
        (List<Menu>) request.getAttribute("allMenusByRestaurant");

if (allMenusByRestaurant != null && !allMenusByRestaurant.isEmpty()) {
    for (Menu menu : allMenusByRestaurant) {
%>

    <div class="menu-container">
        <div class="menu-card">

            <img src="<%= menu.getImageUrl() %>" 
                 alt="<%= menu.getName() %>">

            <div class="menu-content">
                <h3><%= menu.getName() %></h3>
                <p><%= menu.getDescription() %></p>

                <div class="price-rating">
                    <span>₹<%= menu.getPrice() %></span>
                    <span class="rating">⭐ <%= menu.getRating() %></span>
                </div>

                <div class="cta">
                    <form action="cart" method="post">
                        <input type="hidden" name="itemId" value="<%= menu.getMenuId() %>">
                        <input type="hidden" name="restaurantId" value="<%= menu.getRestuarentId() %>">
                        <input type="hidden" name="quantity" value="1">
                        <input type="hidden" name="action" value="add">

                        <button type="submit" class="cart-btn">
                          Add To Cart
                        </button>
                        
                    </form>
                </div>
            </div>

        </div>
    </div>

<%
    }
} else {
%>
    <h2 style="text-align:center;">No menu items available for this restaurant</h2>
<%
}
%>

</section>

</body>
</html>
