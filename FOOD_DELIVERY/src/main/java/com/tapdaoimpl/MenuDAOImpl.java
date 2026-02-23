package com.tapdaoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOImpl implements MenuDAO{

	private static final String INSERT_MENU =
			"INSERT INTO menu (restuarentId, name, description, price, rating, imageUrl, type, isAvailable) " +
			"VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	private static final String GET_MENU_BY_MENU_ID = "SELECT * FROM menu WHERE menuId = ?";
	private static final String GET_MENU_BY_RESTAURANT_ID = "SELECT * FROM menu WHERE restuarentId = ?";
	private static final String UPDATE_MENU_QUERY = "UPDATE menu SET name = ?,description = ?, price = ?, rating = ?, imageUrl = ?, type = ?, isAvailable = ? WHERE menuId = ?";
	private static final String DELETE_MENU_QUERY = "DELETE FROM menu WHERE menuId = ?";
	private static final String GET_AVAILABLE_ITEMS_IN_RESTAURANT = "SELECT * FROM menu WHERE restuarentId = ? and isAvailable = true";
	private static final String GET_MENU_BY_TYPE = "SELECT * FROM menu WHERE type = ?";
	@Override
	public int addMenu(Menu menu) {
	    int result = 0;

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement stmt = connection.prepareStatement(INSERT_MENU)) {

	        stmt.setInt(1, menu.getRestuarentId());
	        stmt.setString(2, menu.getName());
	        stmt.setString(3, menu.getDescription());
	        stmt.setDouble(4, menu.getPrice());
	        stmt.setDouble(5, menu.getRating());
	        stmt.setString(6, menu.getImageUrl());
	        stmt.setString(7, menu.getType());
	        stmt.setBoolean(8, menu.getIsAvailable());

	        result = stmt.executeUpdate(); // ✅ THIS WAS MISSING

	        System.out.println("Menu inserted rows: " + result);

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return result;
	}
	@Override
	public Menu getMenu(int menuId) {
Menu menu = null;
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement pstmt = connection.prepareStatement(GET_MENU_BY_MENU_ID);) {
			
			pstmt.setInt(1, menuId);
			
			ResultSet res = pstmt.executeQuery();
			if(res.next())
			{
				menu = extractAll(res);
			}
		
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menu;
	}
	
	

	

	@Override
public int updateMenu(Menu menu) {
		
		int res = 0;
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(UPDATE_MENU_QUERY);) {
			
			stmt.setString(1, menu.getName());
			stmt.setString(2, menu.getDescription());
			stmt.setDouble(3, menu.getPrice());
			stmt.setDouble(4, menu.getRating()); // FIXED
			stmt.setString(5, menu.getImageUrl());
			stmt.setString(6, menu.getType());
			stmt.setBoolean(7, menu.getIsAvailable());
			stmt.setInt(8, menu.getMenuId());
			res = stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

		
	

	@Override
	public int deleteMenu(int menuId) {
		
			
			int res = 0;
			
			try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt = connection.prepareStatement(DELETE_MENU_QUERY);) {
				
				pstmt.setInt(1, menuId);
				
				res = pstmt.executeUpdate();
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			return res;
		}
	

	

	

	private Menu extractAll(ResultSet res) throws SQLException {
		Menu menu;
		int menuId = res.getInt("menuId");
		int restuarentId = res.getInt("restuarentId");
		String name = res.getString("name");
		String description = res.getString("description");
		double price = res.getDouble("price");
		double rating = res.getDouble("rating");
		String imageUrl = res.getString("imageUrl");
		String type = res.getString("type");
		boolean isAvailable = res.getBoolean("isAvailable");
		
		menu = new Menu(menuId, restuarentId, name, description, price, rating, imageUrl, type, isAvailable);
		return menu;
	}

	@Override
	public List<Menu> getMenuByRestaurant(int restaurantId) {
ArrayList<Menu> menuList = new ArrayList<Menu>();
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement pstmt = connection.prepareStatement(GET_MENU_BY_RESTAURANT_ID);) {
			
			pstmt.setInt(1, restaurantId);
			
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				Menu menu = extractAll(res);
				menuList.add(menu);
			}
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		return menuList;
	}
	

	@Override
	public List<Menu> getAvailableMenuItems(int restaurantId) {
ArrayList<Menu> menuList = new ArrayList<Menu>();
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement pstmt = connection.prepareStatement(GET_AVAILABLE_ITEMS_IN_RESTAURANT);) {
			
			pstmt.setInt(1, restaurantId);
			ResultSet resultSet = pstmt.executeQuery();
			
			while(resultSet.next())
			{
				Menu all = extractAll(resultSet);
				menuList.add(all);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menuList;
	}

	@Override
	public List<Menu> getMenuByType(String type) {
ArrayList<Menu> menuList = new ArrayList<Menu>();
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement pstmt = connection.prepareStatement(GET_MENU_BY_TYPE);) {
			
			pstmt.setString(1, type);
			
			ResultSet resultSet = pstmt.executeQuery();
			
			while(resultSet.next())
			{
				Menu all = extractAll(resultSet);
				menuList.add(all);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menuList;
	}

	
}
