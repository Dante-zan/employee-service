package com.invex.employees.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.validation.ValidAgeBirthDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ValidAgeBirthDate
public class BaseEmployeeDto {

	@Size(max = 50, message = EmployeeConstants.FIRST_NAME_SIZE)
	private String firstName;

	@Size(max = 50, message = EmployeeConstants.MIDDLE_NAME_SIZE)
	private String middleName;

	@Size(max = 50, message = EmployeeConstants.LAST_NAME_SIZE)
	private String lastName;

	@Size(max = 50, message = EmployeeConstants.SECOND_LAST_NAME_SIZE)
	private String secondLastName;

	@Min(value = 18, message = EmployeeConstants.AGE_MINIMUM_MESSAGE)
	@Max(value = 100, message = EmployeeConstants.AGE_MAXIMUM_MESSAGE)
	private Integer age;

	@Pattern(regexp = EmployeeConstants.INVALID_GENDER_REGEX, message = EmployeeConstants.GENDER_INVALID_WITH_VALUES_MESSAGE)
	private String gender;

	@Past(message = EmployeeConstants.BIRTH_DATE_PAST_MESSAGE)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = EmployeeConstants.DATE_FORMAT)
	private LocalDate birthDate;

	@Size(max = 100, message = EmployeeConstants.POSITION_SIZE)
	private String position;

	private Boolean active;

}
