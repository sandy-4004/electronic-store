package com.electronicStore.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.electronicStore.entities.CartItem;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Integer> {

}
