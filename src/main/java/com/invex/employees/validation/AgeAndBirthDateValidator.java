package com.invex.employees.validation;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.dto.BaseEmployeeDto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AgeAndBirthDateValidator implements ConstraintValidator<ValidAgeBirthDate, BaseEmployeeDto> {

	@Override
	public boolean isValid(BaseEmployeeDto request, ConstraintValidatorContext context) {

		Integer age = request.getAge();
		LocalDate birthDate = request.getBirthDate();

		// @Notnull valida maneja los obligatorios
		if (age == null || birthDate == null) {
			return true;
		}

		// @Past valida se encarga de validarlo
		if (birthDate.isAfter(LocalDate.now(ZoneId.systemDefault()))) {
			return true;
		}

		int calculatedAge = Period.between(birthDate, LocalDate.now(ZoneId.systemDefault())).getYears();
		boolean isValid = calculatedAge == age;

		if (!isValid) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate(
					String.format(EmployeeConstants.AGE_NOT_MATCH_DATE_BIRTH, age, birthDate, calculatedAge))
					.addPropertyNode(EmployeeConstants.AGE).addConstraintViolation();
		}

		return isValid;
	}
}
