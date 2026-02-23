package com.tap.dao;

import java.util.List;


import com.tap.model.OrderItem;

public interface OrderItemDAO {
	int addOrderItem(OrderItem orderItem);
	OrderItem getOrderItem(int orderItemId);
	void updateOrderItem(OrderItem orderItem);
	int deleteOrderItem(int orderItemid);
	List<OrderItem> getAllOrderItem();
	List<OrderItem> getAllOrderItemsByOrderId(int orderId);
}
