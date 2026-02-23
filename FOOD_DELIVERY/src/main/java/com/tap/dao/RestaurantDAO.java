package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;


public interface RestaurantDAO {

	 int addRestaurant(Restaurant restaurant);
	 Restaurant getRestaurant(int restuarentId);
	 void updateRestaurant(Restaurant restaurant);
	 int deleteRestaurant(int restuarentId);
	 List<Restaurant> getAllRestaurant();
}
