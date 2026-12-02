package com.invex.employees.validation;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.exception.InvalidEmployeeDataException;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ValidateUtil {

	public static void validateAgeConsistency(Integer age, LocalDate birthDate) {
		int expectedAge = Period.between(birthDate, LocalDate.now(ZoneId.systemDefault())).getYears();
		if (age != expectedAge) {
			throw new InvalidEmployeeDataException(
					String.format(EmployeeConstants.UPD_AGE_NOT_MATCH_DATE_BIRTH, age, birthDate, expectedAge));
		}

	}

}
