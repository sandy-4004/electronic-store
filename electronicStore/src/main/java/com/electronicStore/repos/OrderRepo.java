package com.electronicStore.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.Order;
import com.electronicStore.entities.User;

public interface OrderRepo extends JpaRepository<Order,String> {
	
	List<Order> findByUser(User user);

}
