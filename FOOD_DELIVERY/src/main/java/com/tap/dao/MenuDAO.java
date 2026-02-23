package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;


public interface MenuDAO {
	int addMenu(Menu menu);
	
	Menu getMenu(int menuId);
	
	int updateMenu(Menu menu);
	
	int deleteMenu(int menuId);
	
	List<Menu> getMenuByRestaurant(int restaurantId);
	    
	List<Menu> getAvailableMenuItems(int restaurantId);

	List<Menu> getMenuByType(String type); // VEG / NON_VEG
}
