package com.tap.servlets;

import java.io.IOException;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;
import com.tapdaoimpl.MenuDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		Integer oldRestaurantId = (Integer)session.getAttribute("oldRestaurantId");
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		if(cart == null || oldRestaurantId != restaurantId) {
			
			cart = new Cart();
			
			session.setAttribute("cart", cart);
			
			session.setAttribute("oldRestaurantId", restaurantId);
			
		}
		
		String action = req.getParameter("action");
		
		if(action.equals("add")) {
			
			addItemToCart(req,cart);
			
		}else if(action.equals("update")){
			
			updateItemOfCart(req,cart);
			
		}else if(action.equals("delete")) {
			deleteItemOfCart(req,cart);
		}
		
		
		resp.sendRedirect("cart.jsp");
		
	}

//delete method
private void deleteItemOfCart(HttpServletRequest req, Cart cart) {
	int itemId = Integer.parseInt(req.getParameter("itemId"));
	
	cart.removeItem(itemId);
}


//update method
private void updateItemOfCart(HttpServletRequest req, Cart cart) {

   int  itemId = Integer.parseInt(req.getParameter("itemId"));
   int quantity = Integer.parseInt(req.getParameter("quantity"));
    cart.updateItem(itemId, quantity);
    

}



//add item method
private void addItemToCart(HttpServletRequest req, Cart cart) {
	Integer itemId = Integer.valueOf(req.getParameter("itemId"));
	Integer quantity = Integer.valueOf(req.getParameter("quantity"));
	MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
	Menu menu = menuDAOImpl.getMenu(itemId);
	String itemName = menu.getName();
	double itemPrice = menu.getPrice();
	CartItem cartItem = new CartItem(itemId, itemName, quantity, itemPrice);
	 cart.addItem(cartItem);
}

}
