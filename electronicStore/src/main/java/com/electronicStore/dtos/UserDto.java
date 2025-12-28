package com.electronicStore.dtos;

import com.electronicStore.imageValidation.ImageValidation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Data
public class UserDto {
	
	private String id;
	
	@Size(min = 4,max = 29,message = "invalid name!!!")
	private String name;
	@NotBlank(message = "invalid email!!!")
	private String email;
	
	@NotBlank(message = "password is required..")
	private String password;
	
	@NotBlank(message = "tell something ABOUT yourself...")
	private String about;
	
	private String address;
	
	@ImageValidation
	private String imageName;

}
