package com.invex.employees.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.invex.employees.constants.EmployeeTestConstants;
import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.model.Employee;

class EmployeeMapperTest {

	private EmployeeMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new EmployeeMapper();
	}

	@Test
	void shouldConvertToEntityMap_whenAllFieldsOk() {
		EmployeeCreateRequest request = EmployeeCreateRequest.builder()
				.firstName(EmployeeTestConstants.FIRST_NAME_CARLOS)
				.middleName(EmployeeTestConstants.MIDDLE_NAME_ALBERTO).lastName(EmployeeTestConstants.LAST_NAME_MENDOZA)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_RUIZ).age(EmployeeTestConstants.AGE_32)
				.gender(EmployeeTestConstants.GENDER_MALE)
				.birthDate(LocalDate.of(EmployeeTestConstants.YEAR_1994, EmployeeTestConstants.MONTH_MAY,
						EmployeeTestConstants.DAY_15))
				.position(EmployeeTestConstants.POSITION_CLOUD_ARCHITECT).active(false).build();

		Employee entity = mapper.convertToEntity(request);

		assertNotNull(entity);
		assertFalse(entity.getActive());
	}

	@Test
	void shouldConvertToEntity_whenActiveNullDefaultTrue() {
		EmployeeCreateRequest request = EmployeeCreateRequest.builder()
				.firstName(EmployeeTestConstants.FIRST_NAME_LAURA)
				.lastName(EmployeeTestConstants.LAST_NAME_GOMEZ_ACCENT)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_PEREZ_ACCENT).age(EmployeeTestConstants.AGE_28)
				.gender(EmployeeTestConstants.GENDER_FEMALE)
				.birthDate(LocalDate.of(EmployeeTestConstants.YEAR_1998, EmployeeTestConstants.MONTH_AUGUST,
						EmployeeTestConstants.DAY_20))
				.position(EmployeeTestConstants.POSITION_DEVSECOPS).active(null).build();

		Employee entity = mapper.convertToEntity(request);

		assertTrue(entity.getActive());
	}

	@Test
	void shouldConvertToResponseMap_whenAllFieldsCorrectly() {
		LocalDateTime now = LocalDateTime.now();
		Employee entity = Employee.builder().id(EmployeeTestConstants.EMPLOYEE_ID_10)
				.firstName(EmployeeTestConstants.FIRST_NAME_ANA)
				.middleName(EmployeeTestConstants.MIDDLE_NAME_SOFIA_ACCENT)
				.lastName(EmployeeTestConstants.LAST_NAME_LOPEZ_ACCENT)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_DIAZ_ACCENT).age(EmployeeTestConstants.AGE_30)
				.gender(EmployeeTestConstants.GENDER_FEMALE)
				.birthDate(LocalDate.of(EmployeeTestConstants.YEAR_1996, EmployeeTestConstants.MONTH_MARCH,
						EmployeeTestConstants.DAY_10))
				.position(EmployeeTestConstants.POSITION_TECH_LEAD).createdAt(now).active(true).build();

		EmployeeResponse response = mapper.convertToResponse(entity);

		assertNotNull(response);
		assertTrue(response.getActive());
	}

	@Test
	void shouldUpdateEntityFromDto_whenUpdateOnlyNonNullFields() {
		Employee existing = Employee.builder().id(EmployeeTestConstants.EMPLOYEE_ID_1)
				.firstName(EmployeeTestConstants.FIRST_NAME_CARLOS)
				.middleName(EmployeeTestConstants.MIDDLE_NAME_ALBERTO).lastName(EmployeeTestConstants.LAST_NAME_MENDOZA)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_RUIZ).age(EmployeeTestConstants.AGE_32)
				.gender(EmployeeTestConstants.GENDER_MALE)
				.birthDate(LocalDate.of(EmployeeTestConstants.YEAR_1994, EmployeeTestConstants.MONTH_MAY,
						EmployeeTestConstants.DAY_15))
				.position(EmployeeTestConstants.POSITION_DEVELOPER_ES).active(true).build();

		EmployeeUpdateRequest updateDTO = EmployeeUpdateRequest.builder()
				.position(EmployeeTestConstants.POSITION_PRINCIPAL_ARCHITECT).age(EmployeeTestConstants.AGE_33)
				.gender(EmployeeTestConstants.GENDER_MALE_LOWER).active(false).build();

		mapper.updateEntityFromDto(updateDTO, existing);

		assertFalse(existing.getActive());
		assertEquals(EmployeeTestConstants.FIRST_NAME_CARLOS, existing.getFirstName());
	}
}
