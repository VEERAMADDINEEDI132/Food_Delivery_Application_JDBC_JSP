package com.tap.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.OrderItem;
import com.tap.model.Orders;
import com.tap.model.User;
import com.tapdaoimpl.OrdersDAOImpl;
import com.tapdaoimpl.OrdersItemDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 🔐 Get existing session (DO NOT create new)
        HttpSession session = req.getSession(false);

        // 🔐 LOGIN CHECK (FIXED)
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");

        // 🔐 CART CHECK
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        // 🔐 RESTAURANT ID CHECK
        Integer restaurantIdObj = (Integer) session.getAttribute("oldRestaurantId");
        if (restaurantIdObj == null) {
            resp.sendRedirect("cart.jsp");
            return;
        }
        int restaurantId = restaurantIdObj;

        // Request parameters
        String address = req.getParameter("address");
        String paymentMethod = req.getParameter("paymentMethod");

        // 🔐 BASIC VALIDATION
        if (address == null || address.trim().isEmpty()) {
            resp.sendRedirect("checkout.jsp?error=Address+Required");
            return;
        }

        // Create Orders object
        Orders orders = new Orders();
        orders.setUserId(user.getUserId());
        orders.setRestaurantId(restaurantId);
        orders.setOrderDate(new Timestamp(System.currentTimeMillis()));
        orders.setAddress(address);
        orders.setStatus("Pending");
        orders.setPaymentMethod(paymentMethod);

        // Calculate total amount
        double totalAmount = 0.0;
        for (CartItem item : cart.getItems().values()) {
            totalAmount += item.getQuantity() * item.getPrice();
        }
        orders.setTotalAmount(totalAmount);

        // Save order
        OrdersDAOImpl ordersDAOImpl = new OrdersDAOImpl();
        int orderId = ordersDAOImpl.addOrders(orders);

        // Save order items
        OrdersItemDAOImpl ordersItemDAOImpl = new OrdersItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {

            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(orderId);
            orderItem.setOrderItemId(item.getItemId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setTotalPrice(item.getQuantity() * item.getPrice());

            ordersItemDAOImpl.addOrderItem(orderItem);
        }

        // 🧹 Clear cart after successful order
        session.removeAttribute("cart");
        session.removeAttribute("oldRestaurantId");

        // ✅ Redirect to confirmation page
        resp.sendRedirect("orderConfirmation.jsp");
    }
}
