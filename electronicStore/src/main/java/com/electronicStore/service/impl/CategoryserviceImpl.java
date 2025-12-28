package com.electronicStore.service.impl;

import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.CategoryDto;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.entities.Category;
import com.electronicStore.exceptions.ResourceNotFoundException;
import com.electronicStore.helper.Helper;
import com.electronicStore.repos.Categoryrepo;
import com.electronicStore.services.CategoryService;

@Service
public class CategoryserviceImpl implements CategoryService {

	@Autowired
	private Categoryrepo categoryrepo;

	@Autowired
	private ModelMapper mapper;

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {

		String cId = UUID.randomUUID().toString();
		categoryDto.setCategoryId(cId);
		Category category = mapper.map(categoryDto, Category.class);
		Category savedCategory = categoryrepo.save(category);
		return mapper.map(savedCategory, CategoryDto.class);
	}

	@Override
	public CategoryDto updateCategory(String cId, CategoryDto categoryDto) {
		Category category = categoryrepo.findById(cId)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		category.setTitle(categoryDto.getTitle());
		category.setDescription(categoryDto.getDescription());
		category.setCategoryImage(categoryDto.getCategoryImage());
		Category savedcategory = categoryrepo.save(category);
		return mapper.map(savedcategory, CategoryDto.class);
	}

	@Override
	public ApiResponseMessage delete(String cId) {
		Category category = categoryrepo.findById(cId)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		categoryrepo.delete(category);
		ApiResponseMessage message = ApiResponseMessage.builder().message("Category Deleted !!").success(true)
				.status(HttpStatus.OK).build();
		return message;
	}

	@Override
	public PageableResponse<CategoryDto> getAllCategories(int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Category> page = categoryrepo.findAll(pageable);
		return Helper.getPageableResponse(page, CategoryDto.class);
	}

	@Override
	public CategoryDto getSingleCategory(String title) {
		Category category = categoryrepo.findByTitle(title)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		return mapper.map(category, CategoryDto.class);
	}

}
