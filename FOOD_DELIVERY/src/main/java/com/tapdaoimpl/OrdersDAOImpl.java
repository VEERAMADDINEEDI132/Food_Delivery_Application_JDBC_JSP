package com.tapdaoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrdersDAO;
import com.tap.model.Orders;
import com.tap.util.DBConnection;

public class OrdersDAOImpl implements OrdersDAO {

    private static final String INSERT_ORDER =
            "INSERT INTO orders (userId, restuarentId, totalAmount, orderDate, address, paymentMethod, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String GET_ORDER_BY_ID =
            "SELECT * FROM orders WHERE orderId = ?";

    private static final String UPDATE_ORDER =
            "UPDATE orders SET userId=?, restuarentId=?, totalAmount=?, orderDate=?, address=?, paymentMethod=?, status=? WHERE orderId=?";

    private static final String DELETE_ORDER =
            "DELETE FROM orders WHERE orderId=?";

    private static final String GET_ALL_ORDERS =
            "SELECT * FROM orders";

    // ✅ ADD ORDER
    @Override
    public int addOrders(Orders orders) {

        int orderId = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     INSERT_ORDER, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, orders.getUserId());
            ps.setInt(2, orders.getRestaurantId());
            ps.setDouble(3, orders.getTotalAmount());
            ps.setTimestamp(4, orders.getOrderDate());
            ps.setString(5, orders.getAddress());
            ps.setString(6, orders.getPaymentMethod());
            ps.setString(7, orders.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderId;
    }

    // ✅ GET ORDER BY ID
    @Override
    public Orders getOrders(int ordersId) {

        Orders orders = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ORDER_BY_ID)) {

            ps.setInt(1, ordersId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                orders = new Orders(
                        rs.getInt("orderId"),
                        rs.getInt("userId"),
                        rs.getInt("restuarentId"),
                        rs.getDouble("totalAmount"),
                        rs.getTimestamp("orderDate"),
                        rs.getString("address"),
                        rs.getString("paymentMethod"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // ✅ UPDATE ORDER
    @Override
    public int updateOrders(Orders orders) {

        int rows = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_ORDER)) {

            ps.setInt(1, orders.getUserId());
            ps.setInt(2, orders.getRestaurantId());
            ps.setDouble(3, orders.getTotalAmount());
            ps.setTimestamp(4, orders.getOrderDate());
            ps.setString(5, orders.getAddress());
            ps.setString(6, orders.getPaymentMethod());
            ps.setString(7, orders.getStatus());
            ps.setInt(8, orders.getOrderId());

            rows = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

    // ✅ DELETE ORDER
    @Override
    public int deleteorders(int orderId) {

        int rows = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_ORDER)) {

            ps.setInt(1, orderId);
            rows = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

    // ✅ GET ALL ORDERS
    @Override
    public List<Orders> getAllOrders() {

        List<Orders> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_ORDERS)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Orders(
                        rs.getInt("orderId"),
                        rs.getInt("userId"),
                        rs.getInt("restuarentId"),
                        rs.getDouble("totalAmount"),
                        rs.getTimestamp("orderDate"),
                        rs.getString("address"),
                        rs.getString("paymentMethod"),
                        rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ ORDER ITEMS (OPTIONAL / FUTURE)
    @Override
    public int addOrdersItem(Orders orders) {
        // Implement when order_items table is ready
        return 0;
    }
}
