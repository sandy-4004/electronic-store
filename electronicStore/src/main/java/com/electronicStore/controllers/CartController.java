package com.electronicStore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.CartDto;
import com.electronicStore.entities.AddItemToCartRequest;
import com.electronicStore.services.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {
	
	@Autowired
	private CartService cartService;
	
	@PostMapping("/{userId}")
	public ResponseEntity<CartDto> addItemsToCart(@PathVariable String userId,@RequestBody AddItemToCartRequest request){
		CartDto itemsToCart = cartService.addItemsToCart(userId, request);
		return  ResponseEntity.ok(itemsToCart);
	}

	@DeleteMapping("/{userId}/item/{cartId}")
	public ResponseEntity<ApiResponseMessage> removeCartItem(@PathVariable String userId, @PathVariable Integer cartId){
		cartService.removeItemFromCart(userId, cartId);
		ApiResponseMessage responseMessage = ApiResponseMessage.builder()
		.message("item removed")
		.status(HttpStatus.OK)
		.success(true)
		.build();
		return ResponseEntity.ok(responseMessage);
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<ApiResponseMessage> clearCart(@PathVariable String userId){
		cartService.clearCart(userId);
		ApiResponseMessage responseMessage = ApiResponseMessage.builder()
		.message("item removed")
		.status(HttpStatus.OK)
		.success(true)
		.build();
		return ResponseEntity.ok(responseMessage);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<CartDto> getCarts(@PathVariable String userId){
		CartDto cartDto = cartService.getByUserId(userId);
		return ResponseEntity.ok(cartDto);
	}
}
