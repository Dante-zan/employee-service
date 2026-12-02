package com.invex.employees.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.invex.employees.constant.EmployeeConstants;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = AgeAndBirthDateValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidAgeBirthDate {

	String message() default EmployeeConstants.LOG_AGE_BIRTHDATE;

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
