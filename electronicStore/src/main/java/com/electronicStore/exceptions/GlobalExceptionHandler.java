package com.electronicStore.exceptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.electronicStore.dtos.ApiResponseMessage;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = ResourceNotFoundException.class)
	public ResponseEntity<ApiResponseMessage> handlerForResourceNotFound(ResourceNotFoundException ex) {
		ApiResponseMessage response = ApiResponseMessage.builder().message(ex.getMessage()).status(HttpStatus.NOT_FOUND).success(true)				.build();
		return new ResponseEntity<ApiResponseMessage>(response, HttpStatus.NOT_FOUND);

	}

	
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> methodArgumentNotValidExceptionHandler(
			MethodArgumentNotValidException exception) {
		List<ObjectError> allErrors = exception.getBindingResult().getAllErrors();
		Map<String, Object> response = new HashMap<String, Object>();
		allErrors.stream().forEach((objectError) -> {
			@Nullable
			String message = objectError.getDefaultMessage();
			String field = ((FieldError) objectError).getField();
			response.put(field, message);
		});

		return ResponseEntity.ok(response);

	}
	@ExceptionHandler(value = BadApiRequestException.class)
	public ResponseEntity<ApiResponseMessage> handlerBadApiRequest(BadApiRequestException ex) {
		ApiResponseMessage response = ApiResponseMessage.builder().message(ex.getMessage()).status(HttpStatus.NOT_FOUND).success(false)
				.build();
		return new ResponseEntity<ApiResponseMessage>(response, HttpStatus.NOT_FOUND);

	}

}
