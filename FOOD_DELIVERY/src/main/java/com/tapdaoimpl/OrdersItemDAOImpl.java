package com.tapdaoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrdersItemDAOImpl implements OrderItemDAO {

    // ---------- SQL QUERIES ----------
    private static final String INSERT_ORDER_ITEM_QUERY =
        "INSERT INTO orderitem (orderId, itemName, quantity, totalPrice) VALUES (?,?,?,?)";

    private static final String GET_ITEMS_BY_ORDER_ID_QUERY =
        "SELECT * FROM orderitem WHERE orderId = ?";

    private static final String DELETE_ORDER_ITEM_BY_ORDER_ID_QUERY =
        "DELETE FROM orderitem WHERE orderItemId = ?";

    // ---------- ADD ----------
    @Override
    public int addOrderItem(OrderItem orderItem) {

        int res = 0;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(INSERT_ORDER_ITEM_QUERY)) {

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setString(2, orderItem.getItemName());
            pstmt.setDouble(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getTotalPrice());

            res = pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }

    // ---------- DELETE ----------
    @Override
    public int deleteOrderItem(int orderItemId) {

        int res = 0;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt =
                     connection.prepareStatement(DELETE_ORDER_ITEM_BY_ORDER_ID_QUERY)) {

            pstmt.setInt(1, orderItemId);
            res = pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }

    // ---------- GET BY ORDER ID ----------
    @Override
    public List<OrderItem> getAllOrderItemsByOrderId(int orderId) {

        ArrayList<OrderItem> itemsList = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt =
                     connection.prepareStatement(GET_ITEMS_BY_ORDER_ID_QUERY)) {

            pstmt.setInt(1, orderId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                OrderItem item = extractAll(orderId, rs);
                itemsList.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return itemsList;
    }

    // ---------- HELPER METHOD ----------
    private OrderItem extractAll(int orderId, ResultSet rs) throws SQLException {

        int orderItemId = rs.getInt("orderItemId");
        String itemName = rs.getString("itemName");
        double quantity = rs.getDouble("quantity");
        double totalPrice = rs.getDouble("totalPrice");

        return new OrderItem(orderItemId, orderId, itemName, quantity, totalPrice);
    }

	@Override
	public OrderItem getOrderItem(int orderItemId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<OrderItem> getAllOrderItem() {
		// TODO Auto-generated method stub
		return null;
	}
}
