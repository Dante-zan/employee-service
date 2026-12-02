package com.invex.employees.dto;

import java.time.LocalDate;

import com.invex.employees.constant.EmployeeConstants;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeCreateRequest extends BaseEmployeeDto {

	@NotBlank(message = EmployeeConstants.FIRST_NAME_REQUIRED_MESSAGE)
	@Override
	public String getFirstName() {
		return super.getFirstName();
	}

	@NotBlank(message = EmployeeConstants.LAST_NAME_REQUIRED_MESSAGE)
	@Override
	public String getLastName() {
		return super.getLastName();
	}

	@NotBlank(message = EmployeeConstants.SECOND_LAST_NAME_REQUIRED_MESSAGE)
	@Override
	public String getSecondLastName() {
		return super.getSecondLastName();
	}

	@NotNull(message = EmployeeConstants.AGE_REQUIRED_MESSAGE)
	@Override
	public Integer getAge() {
		return super.getAge();
	}

	@NotNull(message = EmployeeConstants.BIRTH_DATE_REQUIRED_MESSAGE)
	@Override
	public LocalDate getBirthDate() {
		return super.getBirthDate();
	}
	
	@NotBlank(message = EmployeeConstants.GENDER_REQUIRED_MESSAGE)
	@Override
	public String getGender() {
		return super.getGender();
	}

	@NotBlank(message = EmployeeConstants.POSITION_REQUIRED_MESSAGE)
	@Override
	public String getPosition() {
		return super.getPosition();
	}

}