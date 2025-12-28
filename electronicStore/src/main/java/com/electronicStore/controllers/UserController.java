package com.electronicStore.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.electronicStore.dtos.ApiResponseMessage;
import com.electronicStore.dtos.ImageApiResponse;
import com.electronicStore.dtos.PageableResponse;
import com.electronicStore.dtos.UserDto;
import com.electronicStore.services.FileService;
import com.electronicStore.services.UserService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService service;

	@Autowired
	private FileService fileService;

	@Value("${user.profile.image.path}")
	private String path;

	@PostMapping
	public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto userdto) {
		return ResponseEntity.ok(service.create(userdto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserDto> update(@PathVariable String id, @Valid @RequestBody UserDto userdto) {
		return ResponseEntity.ok(service.update(userdto, id));
	}

	@GetMapping("email/{email}")
	public ResponseEntity<UserDto> findByEmail(@PathVariable String email) {
		return ResponseEntity.ok(service.getByEmail(email));
	}

	@GetMapping("search/{keyword}")
	public ResponseEntity<List<UserDto>> search(@PathVariable String keyword) {
		return ResponseEntity.ok(service.search(keyword));
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserDto> findById(@PathVariable String id) {
		return ResponseEntity.ok(service.getById(id));
	}

	@GetMapping
	public ResponseEntity<PageableResponse<UserDto>> findAll(
			@RequestParam(name = "pageNumber", defaultValue = "1", required = false) int pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(name = "srtBy", defaultValue = "name", required = false) String sortBy,
			@RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir) {

		return ResponseEntity.ok(service.getAll(pageNumber, pageSize, sortBy, sortDir));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponseMessage> delete(@PathVariable String id) {
		return ResponseEntity.ok(service.delete(id));
	}

	// uploadimage
	@PostMapping("image/{userId}")
	public ResponseEntity<ImageApiResponse> uploadImage(@PathVariable String userId,
			@RequestParam("imageName") MultipartFile image) throws IOException {
		String imageName = fileService.uploadImage(image, path);

		UserDto userDto = service.getById(userId);
		userDto.setImageName(imageName);
		service.update(userDto, userId);

		ImageApiResponse response = ImageApiResponse.builder().imageName(imageName).message("uploaded")
				.status(HttpStatus.OK).success(true).build();
		return ResponseEntity.ok(response);
	}

	// serve image
	@GetMapping("image/{userId}")
	public void serveImage(@PathVariable String userId, HttpServletResponse response) throws IOException {

		UserDto userDto = service.getById(userId);
		String imageName = userDto.getImageName();

		InputStream resource = fileService.getResource(path, imageName);
		response.setContentType(MediaType.IMAGE_JPEG_VALUE);
		StreamUtils.copy(resource, response.getOutputStream());
	}
}
