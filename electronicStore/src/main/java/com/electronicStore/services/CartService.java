package com.electronicStore.services;

import com.electronicStore.dtos.CartDto;
import com.electronicStore.entities.AddItemToCartRequest;

public interface CartService {
	
	CartDto addItemsToCart(String userId, AddItemToCartRequest request);
	
	void removeItemFromCart(String userId, int cartItem);
	
	void clearCart(String userId);
	
	CartDto getByUserId(String userId);

}
