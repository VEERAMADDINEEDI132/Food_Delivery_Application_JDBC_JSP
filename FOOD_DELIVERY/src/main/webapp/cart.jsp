<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.*"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Cart</title>

<!-- External CSS -->
<link rel="stylesheet" href="car.css">

</head>

<body>

	<h1>Your Cart</h1>

	<div class="cart-container">

		<%
		    Cart cart = (Cart) session.getAttribute("cart");
		    Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

		    if (cart != null && !cart.getItems().isEmpty()) {
		        for (CartItem item : cart.getItems().values()) {
		%>

		<div class="cart-item">

			<div class="cart-item-details">
				<h3><%= item.getName() %></h3>
				<p>Price: ₹<%= item.getPrice() %></p>
				<p>Total: ₹<%= item.getPrice() * item.getQuantity() %></p>
			</div>

			<div class="quantity-controls">

				<form action="cart" method="post">
					<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
					<input type="hidden" name="action" value="update">
					<input type="hidden" name="restaurantId" value="<%= restaurantId %>">
					<input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
					<button class="quantity-btn">+</button>
				</form>

				<p><%= item.getQuantity() %></p>

				<form action="cart" method="post">
					<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
					<input type="hidden" name="action" value="update">
					<input type="hidden" name="restaurantId" value="<%= restaurantId %>">
					<input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
					<button class="quantity-btn" <%= item.getQuantity() == 1 ? "disabled" : "" %>>-</button>
				</form>

			</div>

			<form action="cart" method="post">
				<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
				<input type="hidden" name="restaurantId" value="<%= restaurantId %>">
				<input type="hidden" name="action" value="delete">
				<button class="remove-btn">Remove</button>
			</form>

		</div>

		<%
		        }
		%>

		<div class="total">
			Grand Total: ₹<%= cart.getTotalPrice() %>
		</div>

		<div class="cart-actions">
			<a href="menu?restaurantId=<%= restaurantId %>" class="add-items-btn">
				Add More Items
			</a>

			<form action="checkout.jsp">
				<button class="proceed-to-checkout-btn">Proceed to Checkout</button>
			</form>
		</div>

		<%
		    } else {
		%>

		<p class="empty-cart">Your cart is empty</p>

		<div class="cart-actions">
			<a href="restaurant" class="add-items-btn">Add Items</a>
		</div>

		<%
		    }
		%>

	</div>

</body>
</html>
