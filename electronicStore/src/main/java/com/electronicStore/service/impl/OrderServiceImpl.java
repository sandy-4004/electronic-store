package com.electronicStore.service.impl;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.electronicStore.dtos.OrderDto;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.UserDto;
import com.electronicStore.entities.Cart;
import com.electronicStore.entities.CartItem;
import com.electronicStore.entities.Order;
import com.electronicStore.entities.OrderItem;
import com.electronicStore.entities.User;
import com.electronicStore.exceptions.BadApiRequestException;
import com.electronicStore.exceptions.ResourceNotFoundException;
import com.electronicStore.helper.Helper;
import com.electronicStore.repos.CartRepo;
import com.electronicStore.repos.OrderRepo;
import com.electronicStore.repos.UserRepo;
import com.electronicStore.services.OrderService;

import jakarta.transaction.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private CartRepo cartRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Transactional
	@Override
	public OrderDto create(OrderDto dto, String userId) {
		//feth user
		User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not Found.."));
		
		//feth cart
		Cart cart = cartRepo.findByUser(user).orElseThrow(() -> new ResourceNotFoundException("Cart not Assinged.."));
		
		List<CartItem> items = cart.getItems();
		if(items.size()<=0) {
			throw new BadApiRequestException("Invalid number of cart items");
		}
		
		//createOrder
		
		Order order=Order.builder()
				.billingAddress(dto.getBillingAddress())
				.billingName(dto.getBillingName())
				.billingPhone(dto.getBillingPhone())
				.deliveredDate(dto.getDeliveredDate())
				.orderedDate(new Date())
				.orderStatus(dto.getOrderStatus())
				.paymentStatus(dto.getPaymentStatus())
				.orderId(UUID.randomUUID().toString())
				.user(user)
				.build();
		
		//orderitems,ammount
		
		
		List<OrderItem> orderItems = items.stream().map(cartItem->{
			
			//cartitem->orderitem
			OrderItem orderItem = OrderItem.builder()
			.product(cartItem.getProduct())
			.quantity(cartItem.getQuantity())
			.totalPrice(cartItem.getQuantity()*cartItem.getProduct().getDisscountedPrice())
			.order(order)
			.build();
			return orderItem;
		}).collect(Collectors.toList());
		
		order.setItems(orderItems);
		int orderAmount = orderItems.stream()
		        .mapToInt(OrderItem::getTotalPrice)
		        .sum();

		order.setOrderAmount(orderAmount);
		
		cart.getItems().clear();
		cartRepo.save(cart);
		
		Order savedOrder = orderRepo.save(order);
		
		return mapper.map(savedOrder, OrderDto.class);
	}

	@Transactional
	@Override
	public void remove(String oId) {
	    if (!orderRepo.existsById(oId)) {
	        throw new ResourceNotFoundException("Order not found");
	    }
	    orderRepo.deleteById(oId);
	}


	@Override
	public List<OrderDto> getOrders(String userId) {
		// TODO Auto-generated method stub
		User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not Found.."));
		
		List<Order> orderList = orderRepo.findByUser(user);
		List<OrderDto> orderDtos = orderList.stream().map(order->
			mapper.map(order, OrderDto.class)
		).collect(Collectors.toList());

		return orderDtos;
	}

	@Override
	public PageableResponse<OrderDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir) {

			Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());

			Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
			
			Page<Order> page = orderRepo.findAll(pageable);
			
		return Helper.getPageableResponse(page, OrderDto.class);
	}

}
