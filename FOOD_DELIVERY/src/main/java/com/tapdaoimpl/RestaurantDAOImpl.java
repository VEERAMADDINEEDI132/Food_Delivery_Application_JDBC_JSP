package com.tapdaoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;

import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO{

	private static final String INSERT_RESTAURANT= "INSERT INTO restaurant (restuarentId,restaurantName,adminId,address,cuisineType,rating,eta,imageUrl,isAvailable)"
	+"values(?,?,?,?,?,?,?,?,?)";
	private static final String GET_RESTAURANT_ID = "SELECT * from restaurant WHERE restuarentId=?";
	private static final String UPDATE_RESTAURANT = "UPDATE restaurant SET restaurantName=?,address=?,cuisineType=?,rating=?"+"WHERE restaurantId=?";
	private static final String DELETE_RESTAURANT_DATA = "DELETE from restaurant WHERE restuarentId=?";
	private static final String GET_ALL_RESTAURANT_ID = "SELECT * from restaurant";

	@Override
	public int addRestaurant(Restaurant restaurant) {
		
		int res=0;
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(INSERT_RESTAURANT);	){
			
			
			stmt.setInt(1, restaurant.getRestaurantId());
			stmt.setString(2, restaurant.getRestaurantName());
			stmt.setInt(3, restaurant.getAdminId());
			stmt.setString(4, restaurant.getAddress());
			stmt.setString(5, restaurant.getCuisineType());
			stmt.setDouble(6, restaurant.getRating());
			stmt.setInt(7, restaurant.getEta());
			stmt.setString(8, restaurant.getImageUrl());
			stmt.setBoolean(9, restaurant.getIsAvailable());
			res = stmt.executeUpdate();
		
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return res;
	}

	@Override
	public Restaurant getRestaurant(int restuarentId) {
		Restaurant restaurant = null;

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement stmt = connection.prepareStatement(GET_RESTAURANT_ID)) {

	        stmt.setInt(1, restuarentId);
	        ResultSet res = stmt.executeQuery();

	        while(res.next()) {
	        	int restuarentId1 = res.getInt("restuarentId");
	        	String restaurentname = res.getString("restaurantName");
	        	int adminid = res.getInt("adminId");
	        	String address = res.getString("address");
	        	String cuisinetype = res.getString("cuisineType");
	        	double rating = res.getDouble("rating");
	        	int eta = res.getInt("eta");
	        	String imageurl = res.getString("imageUrl");
	        	boolean isavailable = res.getBoolean("isAvailable");
	        	
	            // FIXED: assign to variable user
	            restaurant = new Restaurant(restuarentId1,restaurentname ,adminid, address, cuisinetype, rating, eta, imageurl, isavailable);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return restaurant;
	}
		
	
	@Override
	public void updateRestaurant(Restaurant restaurant) {
		
		
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(UPDATE_RESTAURANT);){
			
			stmt.setString(1, restaurant.getRestaurantName());
			stmt.setString(2, restaurant.getAddress());
			stmt.setString(3, restaurant.getCuisineType());
			stmt.setDouble(4,restaurant.getRating());
			
			int executeUpdate = stmt.executeUpdate();
			System.out.println(executeUpdate );
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public int deleteRestaurant(int restuarentId) {
		int res=0;
		
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(DELETE_RESTAURANT_DATA);){
			
			
			stmt.setInt(1, restuarentId);
			 res = stmt.executeUpdate();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return res;
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		List<Restaurant> ListOfRestaurant = new ArrayList<Restaurant>();
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(GET_ALL_RESTAURANT_ID );
			ResultSet res = stmt.executeQuery();
	        System.out.println(res);
			 while(res.next()) {
		        	int restuarentId = res.getInt("restuarentId");
		        	String restaurentname = res.getString("restaurantName");
		        	int adminid = res.getInt("adminId");
		        	String address = res.getString("address");
		        	String cuisinetype = res.getString("cuisineType");
		        	double rating = res.getDouble("rating");
		        	int eta = res.getInt("eta");
		        	String imageurl = res.getString("imageUrl");
		        	boolean isavailable = res.getBoolean("isAvailable");
		        	
		            // FIXED: assign to variable user
		          Restaurant  restaurant = new Restaurant(restuarentId,restaurentname ,adminid, address, cuisinetype, rating, eta, imageurl, isavailable);
		          ListOfRestaurant.add(restaurant);
			 }
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
				return ListOfRestaurant;
	}

	

}
