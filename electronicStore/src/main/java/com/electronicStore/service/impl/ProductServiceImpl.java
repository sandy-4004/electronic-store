package com.electronicStore.service.impl;

import java.util.Date;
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
import com.electronicStore.dtos.ProductDto;
import com.electronicStore.entities.Category;
import com.electronicStore.entities.Product;
import com.electronicStore.exceptions.ResourceNotFoundException;
import com.electronicStore.helper.Helper;
import com.electronicStore.repos.Categoryrepo;
import com.electronicStore.repos.ProductRepo;
import com.electronicStore.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private Categoryrepo categoryrepo;
	
	@Autowired
	private ModelMapper mapper;

	@Override
	public ProductDto createProduct(ProductDto productDto) {
		String pid = UUID.randomUUID().toString();
		productDto.setProductId(pid);
		productDto.setAddedDate(new Date());
		productDto.setLastUpdate(new Date());
		Product product = mapper.map(productDto, Product.class);
		Product savedProduct = productRepo.save(product);
		return mapper.map(savedProduct, ProductDto.class);
	}

	@Override
	public ProductDto updateproduct(String pId, ProductDto productDto) {
		Product product = productRepo.findById(pId).orElseThrow(() -> new ResourceNotFoundException("Product not found !!"));
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setQuantity(productDto.getQuantity());
		product.setInStock(productDto.isInStock());
		product.setDisscountedPrice(productDto.getDisscountedPrice());
		product.setLastUpdate(new Date());
		product.setProductImage(productDto.getProductImage());
		Product savedProduct = productRepo.save(product);
		return mapper.map(savedProduct, ProductDto.class);
	}

	@Override
	public ApiResponseMessage deleteProduct(String pId) {
		Product product = productRepo.findById(pId).orElseThrow(() -> new ResourceNotFoundException("Product not found !!"));
		productRepo.delete(product);
		ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder().message("Product Deleted successfully!!!").success(true).status(HttpStatus.OK).build();
		return apiResponseMessage;
	}

	@Override
	public PageableResponse<ProductDto> getAllProduct(int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Product> page = productRepo.findAll(pageable);
		return Helper.getPageableResponse(page, ProductDto.class);
	}

	@Override
	public PageableResponse<ProductDto> search(String keyword, int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Product> page = productRepo.findByNameContaining(keyword, pageable);
		return Helper.getPageableResponse(page, ProductDto.class);
	}

	@Override
	public PageableResponse<ProductDto> stockAvailable(int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Product> page = productRepo.findByInStockTrue(pageable);
		return Helper.getPageableResponse(page, ProductDto.class);
	}

	@Override
	public ProductDto createWithCategoryId(String cId, ProductDto productDto) {
		// feth the category
		Category category = categoryrepo.findById(cId)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		CategoryDto categoryDto = mapper.map(category, CategoryDto.class);
		String pid = UUID.randomUUID().toString();
		productDto.setProductId(pid);
		productDto.setAddedDate(new Date());
		productDto.setLastUpdate(new Date());
		productDto.setCategories(categoryDto);
		Product product = mapper.map(productDto, Product.class);
		Product savedProduct = productRepo.save(product);
		return mapper.map(savedProduct, ProductDto.class);
	}

	@Override
	public ProductDto updateProductWithCategory(String cId, String pId) {
		// TODO Auto-generated method stub
		Category category = categoryrepo.findById(cId)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		Product product = productRepo.findById(pId).orElseThrow(() -> new ResourceNotFoundException("Product not found !!"));
		product.setCategories(category);
		Product savedProduct = productRepo.save(product);

		return mapper.map(savedProduct, ProductDto.class);
	}

	@Override
	public PageableResponse<ProductDto> getProductOfCategory(String cId, int pageNumber, int pageSize,
			String sortBy, String sortDir) {
		// TODO Auto-generated method stub
		Category category = categoryrepo.findById(cId)
				.orElseThrow(() -> new ResourceNotFoundException("Category Not Found!!!"));
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Product> page = productRepo.findByCategories(category,pageable);
		return Helper.getPageableResponse(page, ProductDto.class);
		
	}

}
