package com.electronicStore.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.User;




public interface UserRepo extends JpaRepository<User, String> {

	Optional<User> findByEmail(String email);

	Optional<List<User>> findByNameContaining(String keyword);

}
