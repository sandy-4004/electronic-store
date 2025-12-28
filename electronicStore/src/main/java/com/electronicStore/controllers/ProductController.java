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
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.ProductDto;
import com.electronicStore.services.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductService productService;

	// create
	@PostMapping
	public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody ProductDto productDto) {
		return ResponseEntity.ok(productService.createProduct(productDto));

	}

	// update
	@PutMapping("/{pId}")
	public ResponseEntity<ProductDto> updateProduct(@PathVariable String pId,@Valid @RequestBody ProductDto productDto) {
		return ResponseEntity.ok(productService.updateproduct(pId, productDto));
	}

	// delete
	@DeleteMapping("/{pId}")
	public ResponseEntity<ApiResponseMessage> deleteProduct(@PathVariable String pId) {
		return ResponseEntity.ok(productService.deleteProduct(pId));
	}

	// getall
	@GetMapping
	public ResponseEntity<PageableResponse<ProductDto>> getAllProduct(
			@RequestParam(name = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir,
			@RequestParam(name = "sortBy", defaultValue = "name", required = false) String sortBy) {
		PageableResponse<ProductDto> pageableResponse = productService.getAllProduct(pageNumber, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(pageableResponse);
	}

	// search
	@GetMapping("/{keyword}")
	public ResponseEntity<PageableResponse<ProductDto>> search(@PathVariable String keyword,
			@RequestParam(name = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir,
			@RequestParam(name = "sortBy", defaultValue = "name", required = false) String sortBy) {
		PageableResponse<ProductDto> pageableResponse = productService.search(keyword, pageNumber, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(pageableResponse);
	}

	// instock
	@GetMapping("/available")
	public ResponseEntity<PageableResponse<ProductDto>> available(
			@RequestParam(name = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir,
			@RequestParam(name = "sortBy", defaultValue = "name", required = false) String sortBy) {
		PageableResponse<ProductDto> pageableResponse = productService.stockAvailable(pageNumber, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(pageableResponse);
	}
}
