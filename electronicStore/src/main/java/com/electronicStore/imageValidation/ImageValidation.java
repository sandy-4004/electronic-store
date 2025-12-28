package com.electronicStore.imageValidation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = {ImageNameValidation.class })
@Target({ METHOD, FIELD ,PARAMETER})
@Retention(RUNTIME)
public @interface ImageValidation {
	String message() default "invalid imageName!!!!";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

	

}
