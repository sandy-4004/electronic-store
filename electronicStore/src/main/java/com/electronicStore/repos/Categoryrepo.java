package com.electronicStore.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.Category;

public interface Categoryrepo extends JpaRepository<Category, String> {

	Optional<Category> findByTitle(String title);

}
