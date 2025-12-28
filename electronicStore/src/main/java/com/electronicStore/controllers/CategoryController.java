package com.electronicStore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.CategoryDto;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.ProductDto;
import com.electronicStore.services.CategoryService;
import com.electronicStore.services.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	@Autowired
	private ProductService productService;

	// create
	@PostMapping
	public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
		CategoryDto category = categoryService.createCategory(categoryDto);
		return ResponseEntity.ok(category);
	}

	// update
	@PutMapping("/{cId}")
	public ResponseEntity<CategoryDto> updateCategory(@PathVariable String cId,
			@Valid @RequestBody CategoryDto categoryDto) {
		CategoryDto category = categoryService.updateCategory(cId, categoryDto);
		return ResponseEntity.ok(category);
	}

	// delete
	@DeleteMapping("/{cId}")
	public ResponseEntity<ApiResponseMessage> deletecategory(@PathVariable String cId) {
		ApiResponseMessage responseMessage = categoryService.delete(cId);
		return ResponseEntity.ok(responseMessage);
	}

	// getall
	@GetMapping
	public ResponseEntity<PageableResponse<CategoryDto>> getAllCategory(
			@RequestParam(name = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir,
			@RequestParam(name = "sortBy", defaultValue = "title", required = false) String sortBy) {
		PageableResponse<CategoryDto> pageableResponse = categoryService.getAllCategories(pageNumber, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(pageableResponse);
	}

	// getbytitle
	@GetMapping("/{title}")
	public ResponseEntity<CategoryDto> getByTitle(@PathVariable String title) {
		CategoryDto category = categoryService.getSingleCategory(title);
		return ResponseEntity.ok(category);
	}

	@PostMapping("/{cId}/products")
	public ResponseEntity<ProductDto> createCategory(@PathVariable String cId, @RequestBody ProductDto productDto) {
		ProductDto dto = productService.createWithCategoryId(cId, productDto);
		return ResponseEntity.ok(dto);
	}

	@PutMapping("/{cId}/product/{pId}")
	public ResponseEntity<ProductDto> updateProductWithCategory(@PathVariable String cId, @PathVariable String pId) {
		ProductDto updateProductWithCategory = productService.updateProductWithCategory(cId, pId);
		return ResponseEntity.ok(updateProductWithCategory);
	}

	@GetMapping("/{cId}/products")
	public ResponseEntity<PageableResponse<ProductDto>> getAllCategory(@PathVariable String cId,
			@RequestParam(name = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir,
			@RequestParam(name = "sortBy", defaultValue = "name", required = false) String sortBy) {
		PageableResponse<ProductDto> pageableResponse = productService.getProductOfCategory(cId, pageNumber, pageSize,
				sortBy, sortDir);
		return ResponseEntity.ok(pageableResponse);
	}

}
