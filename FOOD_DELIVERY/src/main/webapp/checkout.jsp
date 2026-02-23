<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
<link rel="stylesheet" href="check.css">
</head>
<body>

<div class="container">
<h2>Checkout</h2>

<form action="checkout" method="post">

    <!-- ✅ FIXED: Added INPUT FIELD -->
    <label for="address">Delivery Address:</label>
    <input type="text" id="address" name="address" 
           placeholder="Enter your delivery address" required>

    <label for="paymentMethod">Payment Method:</label>
    <select name="paymentMethod" id="paymentMethod" required>
        <option value="Credit Card">Credit Card</option>
        <option value="Debit Card">Debit Card</option>
        <option value="Cash on Delivery">Cash on Delivery</option>
        <option value="UPI">UPI</option>
    </select>

    <input type="submit" value="Place Order"> 

</form>

</div>

</body>
</html>
