package com.electronicStore.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Integer>{

}
