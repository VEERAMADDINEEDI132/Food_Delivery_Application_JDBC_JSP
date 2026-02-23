package com.tap.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
private Map<Integer, CartItem> items;

public Cart() {
	this.items=new HashMap<>();
}
public void addItem(CartItem item) {

    CartItem existingItem = items.get(item.getItemId());

    if (existingItem == null) {
        // ✅ Item not in cart → add fresh
        items.put(item.getItemId(), item);
    } else {
        // ✅ Item already exists → update quantity
        existingItem.setQuantity(
            existingItem.getQuantity() + item.getQuantity()
        );
    }
}


public void updateItem(int itemId, int quantity){
	if(items.containsKey(itemId)) {
		if(quantity <= 0) {
			items.remove(itemId);
		}else {
			CartItem existingcartItem = items.get(itemId);
			existingcartItem.setQuantity(quantity);
		}
	}
}
public void removeItem(int itemId){
	items.remove(itemId);
}
public Map<Integer, CartItem> getItems(){
	return items;
	
}
public double getTotalPrice(){
	double totalPrice=0.0;
	for(CartItem item:items.values()) {
		totalPrice = totalPrice + item.getPrice() * item.getQuantity();
	}
	return totalPrice;
}
public void clear() {
	items.clear();
}
}
