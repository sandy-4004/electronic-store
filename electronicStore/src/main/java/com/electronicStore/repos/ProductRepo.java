package com.electronicStore.repos;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.electronicStore.entities.Category;
import com.electronicStore.entities.Product;

public interface ProductRepo extends JpaRepository<Product, String>{

	Page<Product> findByNameContaining(String keyword, Pageable pageable);

	Page<Product> findByInStockTrue(Pageable pageable);

	Page<Product> findByCategories(Category category, Pageable pageable);
	
	

}
