package com.electronicStore.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.Cart;
import com.electronicStore.entities.User;

public interface CartRepo extends JpaRepository<Cart, String>{

	Optional<Cart> findByUser(User user);

}
