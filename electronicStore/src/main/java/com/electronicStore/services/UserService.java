package com.electronicStore.services;

import java.util.List;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.UserDto;

public interface UserService {

	// create
	UserDto create(UserDto userDto);

	// update
	UserDto update(UserDto userdto, String id);

	// delete
	ApiResponseMessage delete(String id);

	// getall
	PageableResponse<UserDto> getAll(int pageNumber,int pageSize,String sortBy,String sortDir);

	// getbyid
	UserDto getById(String id);

	// getbyemail
	UserDto getByEmail(String email);

	// search
	List<UserDto> search(String keyword);

}

