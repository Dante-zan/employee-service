package com.invex.employees.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.invex.employees.constants.EmployeeTestConstants;
import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.dto.PageResponse;
import com.invex.employees.exception.EmployeeNotFoundException;
import com.invex.employees.mapper.EmployeeMapper;
import com.invex.employees.model.Employee;
import com.invex.employees.repository.EmployeeRepository;
import com.invex.employees.service.impl.EmployeeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

	@InjectMocks
	private EmployeeServiceImpl service;

	@Mock
	private EmployeeRepository repository;

	@Spy
	private EmployeeMapper mapper;

	private Employee sampleEmployee;

	@BeforeEach
	void setUp() {
		mapper = new EmployeeMapper();
		sampleEmployee = Employee.builder().id(EmployeeTestConstants.EMPLOYEE_ID_1)
				.firstName(EmployeeTestConstants.FIRST_NAME_ANA).middleName(EmployeeTestConstants.MIDDLE_NAME_SOFIA)
				.lastName(EmployeeTestConstants.LAST_NAME_LOPEZ)
				.secondLastName(EmployeeTestConstants.LAST_NAME_GOMEZ_ACCENT).age(EmployeeTestConstants.AGE_30)
				.gender(EmployeeTestConstants.GENDER_FEMALE)
				.birthDate(LocalDate.now(ZoneId.systemDefault()).minusYears(EmployeeTestConstants.AGE_30))
				.position(EmployeeTestConstants.POSITION_BACKEND_DEV_ES).createdAt(LocalDateTime.now()).active(true)
				.build();
	}

	@Test
	void shouldFindAllEmployees_whenExistsEmployees() {
		Pageable pageable = mock(Pageable.class);
		Employee emp = new Employee();
		Page<Employee> page = new PageImpl<Employee>(List.of(emp), pageable, 10L);

		when(repository.findAll(pageable)).thenReturn(page);
		PageResponse<EmployeeResponse> result = service.findAll(pageable);
		assertNotNull(result);
	}

	@Test
	void shouldFindById_whenExistsEmployee() {
		when(repository.findById(EmployeeTestConstants.EMPLOYEE_ID_1)).thenReturn(Optional.of(sampleEmployee));
		EmployeeResponse result = service.findById(EmployeeTestConstants.EMPLOYEE_ID_1);
		assertEquals(EmployeeTestConstants.LAST_NAME_LOPEZ, result.getLastName());
	}

	@Test
	void shouldNotFindById_whenEmployeeNotExists() {
		when(repository.findById(EmployeeTestConstants.EMPLOYEE_ID_NOT_FOUND)).thenReturn(Optional.empty());
		assertThrows(EmployeeNotFoundException.class,
				() -> service.findById(EmployeeTestConstants.EMPLOYEE_ID_NOT_FOUND));
	}

	@Test
	void shouldCreateEmployees_whenRequestOk() {
		EmployeeCreateRequest req = EmployeeCreateRequest.builder().firstName(EmployeeTestConstants.FIRST_NAME_ANA)
				.lastName(EmployeeTestConstants.LAST_NAME_LOPEZ)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_GOMEZ).age(EmployeeTestConstants.AGE_29)
				.gender(EmployeeTestConstants.GENDER_FEMALE).birthDate(LocalDate.of(EmployeeTestConstants.YEAR_1997,
						EmployeeTestConstants.MONTH_MARCH, EmployeeTestConstants.DAY_10))
				.position(EmployeeTestConstants.POSITION_BACKEND_DEV_ES).build();

		when(repository.saveAll(anyList())).thenReturn(List.of(sampleEmployee));
		List<EmployeeResponse> created = service.createEmployees(List.of(req));
		assertEquals(EmployeeTestConstants.EXPECTED_LIST_SIZE_1, created.size());
		verify(repository, times(EmployeeTestConstants.EXPECTED_INVOCATIONS_ONCE)).saveAll(anyList());
	}

	@Test
	void shouldUpdateEmployeePartial_whenEmployeeExists() {
		EmployeeUpdateRequest updateReq = EmployeeUpdateRequest.builder()
				.position(EmployeeTestConstants.POSITION_TECH_LEAD).build();
		when(repository.findById(EmployeeTestConstants.EMPLOYEE_ID_1)).thenReturn(Optional.of(sampleEmployee));

		EmployeeResponse updated = service.updateEmployee(EmployeeTestConstants.EMPLOYEE_ID_1, updateReq);
		assertEquals(EmployeeTestConstants.POSITION_TECH_LEAD, updated.getPosition());
		assertEquals(EmployeeTestConstants.FIRST_NAME_ANA, updated.getFirstName());
	}

	@Test
	void shouldDeleteEmployee_whenEmployeeExists() {
		when(repository.findById(EmployeeTestConstants.EMPLOYEE_ID_1)).thenReturn(Optional.of(sampleEmployee));
		doNothing().when(repository).delete(sampleEmployee);
		assertDoesNotThrow(() -> service.deleteEmployee(EmployeeTestConstants.EMPLOYEE_ID_1));
		verify(repository, times(EmployeeTestConstants.EXPECTED_INVOCATIONS_ONCE)).delete(sampleEmployee);
	}

	@Test
	void shouldSearchByName_whenEmployeeMatches() {
		when(repository.searchByName(EmployeeTestConstants.FIRST_NAME_ANA)).thenReturn(List.of(sampleEmployee));
		List<EmployeeResponse> results = service.searchByName(EmployeeTestConstants.FIRST_NAME_ANA);
		assertFalse(results.isEmpty());
	}
}
