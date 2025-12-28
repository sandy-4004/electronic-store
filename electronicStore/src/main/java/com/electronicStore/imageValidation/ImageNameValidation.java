package com.electronicStore.imageValidation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ImageNameValidation  implements ConstraintValidator<ImageValidation, String>{

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		// TODO Auto-generated method stub
		if(value.isBlank()) {
			return false;
		}else
		return true;
	}

}
