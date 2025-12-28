package com.electronicStore.services;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.ProductDto;

public interface ProductService {

	// create
	ProductDto createProduct(ProductDto productDto);

	// update
	ProductDto updateproduct(String pId, ProductDto productDto);

	// delete
	ApiResponseMessage deleteProduct(String pId);

	// getAll
	PageableResponse<ProductDto> getAllProduct(int pageNumber, int pageSize, String sortBy, String sortDir);

	// isStock
	PageableResponse<ProductDto> stockAvailable(int pageNumber, int pageSize, String sortBy, String sortDir);

    //search
	PageableResponse<ProductDto> search(String keyword, int pageNumber, int pageSize, String sortBy, String sortDir);
	
	//create with category
	ProductDto createWithCategoryId(String cId, ProductDto dto);
	
	//update product with category
	ProductDto updateProductWithCategory(String cId, String pId);
	
	//product with special category
	PageableResponse<ProductDto> getProductOfCategory(String cId, int pageNumber, int pageSize, String sortBy, String sortDir);
	
	
	
	
}
