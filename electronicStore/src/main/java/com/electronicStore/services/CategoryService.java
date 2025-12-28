package com.electronicStore.services;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.CategoryDto;
import com.electronicStore.dtos.PageableResponse;

public interface CategoryService {
	
	//create
	CategoryDto createCategory(CategoryDto categoryDto);
	
	//update
	CategoryDto updateCategory(String cId, CategoryDto categoryDto);
	
	//delete
	ApiResponseMessage delete(String cId);
	
	//getAll
	PageableResponse<CategoryDto> getAllCategories(int pageNumber, int pageSize, String sortBy, String sortDir);
	
	//GetSingle
	CategoryDto getSingleCategory(String title);
	
	//Search

}
