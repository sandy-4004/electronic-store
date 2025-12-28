package com.electronicStore.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.electronicStore.dtos.OrderDto;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.services.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // ✅ Place Order
    @PostMapping("/user/{userId}")
    public ResponseEntity<OrderDto> createOrder(
            @RequestBody OrderDto orderDto,
            @PathVariable String userId
    ) {
        OrderDto createdOrder = orderService.create(orderDto, userId);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    // ✅ Delete Order
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String orderId) {
        orderService.remove(orderId);
        return ResponseEntity.noContent().build();
    }

    // ✅ Get Orders of a User
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<OrderDto>> getOrdersByUser(
            @PathVariable String userId
    ) {
        List<OrderDto> orders = orderService.getOrders(userId);
        return ResponseEntity.ok(orders);
    }

    // ✅ Get All Orders (Admin)
    @GetMapping
    public ResponseEntity<PageableResponse<OrderDto>> getAllOrders(
            @RequestParam(value = "pageNumber", defaultValue = "0",required =false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10",required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "orderedDate",required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "desc",required = false) String sortDir
    ) {
        PageableResponse<OrderDto> response =
                orderService.getAll(pageNumber, pageSize, sortBy, sortDir);

        return ResponseEntity.ok(response);
    }
}
