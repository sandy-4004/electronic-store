package com.electronicStore.services;

import java.util.List;

import com.electronicStore.dtos.OrderDto;
import com.electronicStore.dtos.PageableResponse;

public interface OrderService {

	// create order
	OrderDto create(OrderDto dto, String userId);

	// removeorder
	void remove(String oId);

	// getorderof user
	List<OrderDto> getOrders(String userId);

	// getorders
	PageableResponse<OrderDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir);
}
