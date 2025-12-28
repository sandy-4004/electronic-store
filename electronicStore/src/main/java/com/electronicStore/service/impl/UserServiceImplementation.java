package com.electronicStore.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.UserDto;
import com.electronicStore.entities.User;
import com.electronicStore.exceptions.ResourceNotFoundException;
import com.electronicStore.helper.Helper;
import com.electronicStore.repos.UserRepo;
import com.electronicStore.services.UserService;

@Service
public class UserServiceImplementation implements UserService {

	Logger logger = LoggerFactory.getLogger(UserServiceImplementation.class);

	@Autowired
	private UserRepo repo;

	@Autowired
	private ModelMapper mapper;
	
	@Value("${user.profile.image.path}")
	private String imagePath;

	@Override
	public UserDto create(UserDto userDto) {
		String id = UUID.randomUUID().toString();
		userDto.setId(id);
		User user = mapper.map(userDto, User.class);
		User save = repo.save(user);
		UserDto saveddto = mapper.map(save, UserDto.class);
		return saveddto;
	}

	@Override
	public UserDto update(UserDto userdto, String id) {
		User user = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("user with given id is not found!!!"));
		user.setAbout(userdto.getAbout());
		user.setAddress(userdto.getAddress());
		user.setImageName(userdto.getImageName());
		user.setName(userdto.getName());
		user.setPassword(userdto.getPassword());
		User updatedUser = repo.save(user);
		UserDto userDto2 = mapper.map(updatedUser, UserDto.class);
		return userDto2;
	}

	@Override
	public ApiResponseMessage delete(String id) {
		User user = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("user with given id is not found!!!"));
		
		String imageName = user.getImageName();
		
		String fullPath=imagePath+imageName;
		Path path=Paths.get(fullPath);
		try {
			Files.delete(path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		repo.delete(user);
		return ApiResponseMessage.builder().message("deleted successfully").success(true).status(HttpStatus.OK).build();

	}

	@Override
	public PageableResponse<UserDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir) {

		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());

		Pageable pageable = PageRequest.of(pageNumber-1, pageSize, sort);

		Page<User> page = repo.findAll(pageable);

		PageableResponse<UserDto> response = Helper.getPageableResponse(page,UserDto.class );
		
		return response;
	}

	@Override
	public UserDto getById(String id) {

		User user = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("user with given id is not found!!!"));
		return mapper.map(user, UserDto.class);
	}

	@Override
	public UserDto getByEmail(String email) {
		User user = repo.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("user with given email is not found!"));
		return mapper.map(user, UserDto.class);
	}

	@Override
	public List<UserDto> search(String keyword) {

		List<User> users = repo.findByNameContaining(keyword)
				.orElseThrow(() -> new ResourceNotFoundException("user not found!!!"));
		return users.stream().map(user -> mapper.map(user, UserDto.class)).collect(Collectors.toList());

	}

}
