package com.electronicStore.service.impl;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.electronicStore.dtos.CartDto;
import com.electronicStore.entities.AddItemToCartRequest;
import com.electronicStore.entities.Cart;
import com.electronicStore.entities.CartItem;
import com.electronicStore.entities.Product;
import com.electronicStore.entities.User;
import com.electronicStore.exceptions.ResourceNotFoundException;
import com.electronicStore.repos.CartItemRepo;
import com.electronicStore.repos.CartRepo;
import com.electronicStore.repos.ProductRepo;
import com.electronicStore.repos.UserRepo;
import com.electronicStore.services.CartService;

import jakarta.transaction.Transactional;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private ProductRepo productRepo;

	@Autowired
	private CartRepo cartRepo;

	@Autowired
	private CartItemRepo itemRepo;

	@Autowired
	private ModelMapper mapper;

	@Transactional
	@Override
	public CartDto addItemsToCart(String userId, AddItemToCartRequest request) {

	    Product product = productRepo.findById(request.getProductId())
	            .orElseThrow(() -> new ResourceNotFoundException("product not found"));

	    User user = userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("user not found"));

	    Cart cart = cartRepo.findByUser(user).orElseGet(() -> {
	        Cart newCart = new Cart();
	        newCart.setCartId(UUID.randomUUID().toString());
	        newCart.setCreatedAt(new Date());
	        newCart.setUser(user);
	        return newCart;
	    });

	    boolean updated = false;

	    // ✅ MUTATE existing collection
	    for (CartItem item : cart.getItems()) {
	        if (item.getProduct().getProductId().equals(product.getProductId())) {
	            item.setQuantity(request.getQuantity());
	            item.setTotalPrice(request.getQuantity() * product.getDisscountedPrice());
	            updated = true;
	            break;
	        }
	    }

	    // ✅ ADD new item if not found
	    if (!updated) {
	        CartItem cartItem = CartItem.builder()
	                .product(product)
	                .quantity(request.getQuantity())
	                .totalPrice(request.getQuantity() * product.getDisscountedPrice())
	                .cart(cart)
	                .build();

	        cart.getItems().add(cartItem);
	    }

	    return mapper.map(cartRepo.save(cart), CartDto.class);
	}

    
	@Transactional
	@Override
	public void removeItemFromCart(String userId, int cartItemId) {

	    User user = userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("user not found"));

	    Cart cart = cartRepo.findByUser(user)
	            .orElseThrow(() -> new ResourceNotFoundException("cart not found"));

	    CartItem item = itemRepo.findById(cartItemId)
	            .orElseThrow(() -> new ResourceNotFoundException("item not found"));

	    cart.getItems().remove(item);
	    item.setCart(null); // 🔥 important
	}


	@Transactional
	@Override
	public void clearCart(String userId) {

	    User user = userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("user not found"));

	    Cart cart = cartRepo.findByUser(user)
	            .orElseThrow(() -> new ResourceNotFoundException("cart not found"));

	    for (CartItem item : cart.getItems()) {
	        item.setCart(null);
	    }
	    cart.getItems().clear();
	}

	@Override
	public CartDto getByUserId(String userId) {
		User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
		Cart cart = cartRepo.findByUser(user).orElseThrow(() -> new ResourceNotFoundException("cart not Created"));
		return mapper.map(cart, CartDto.class);
	}

}
