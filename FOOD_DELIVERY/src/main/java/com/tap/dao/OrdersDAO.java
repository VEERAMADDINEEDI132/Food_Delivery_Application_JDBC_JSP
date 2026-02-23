package com.tap.dao;

import java.util.List;


import com.tap.model.Orders;

public interface OrdersDAO {
	int addOrdersItem(Orders orders);
	Orders getOrders(int ordersId);
	 int updateOrders(Orders orders);
	 int deleteorders(int orderid);
	 List<Orders> getAllOrders();
	int addOrders(Orders orders);
	
}
