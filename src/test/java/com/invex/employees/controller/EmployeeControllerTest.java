package com.invex.employees.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.invex.employees.config.SecurityConfig;
import com.invex.employees.constants.EmployeeTestConstants;
import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.service.EmployeeService;

@WebMvcTest(EmployeeController.class)
@Import(SecurityConfig.class)
@WithMockUser(username = EmployeeTestConstants.MOCK_USER_ADMIN)
class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@MockitoBean
	private EmployeeService employeeService;

	private EmployeeResponse employeeResponse;
	private EmployeeCreateRequest validRequest;
	private EmployeeUpdateRequest validUpdate;

	@BeforeEach
	void setUp() {
		LocalDate birthDate = LocalDate.now(ZoneId.systemDefault()).minusYears(EmployeeTestConstants.AGE_30);

		employeeResponse = EmployeeResponse.builder().id(EmployeeTestConstants.EMPLOYEE_ID_1)
				.firstName(EmployeeTestConstants.FIRST_NAME_JUAN).middleName(EmployeeTestConstants.MIDDLE_NAME_CARLOS)
				.lastName(EmployeeTestConstants.LAST_NAME_PEREZ)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_LOPEZ).age(EmployeeTestConstants.AGE_30)
				.gender(EmployeeTestConstants.GENDER_MALE).birthDate(birthDate)
				.position(EmployeeTestConstants.POSITION_DEVELOPER)
				.createdAt(LocalDateTime.of(EmployeeTestConstants.YEAR_2026, EmployeeTestConstants.MONTH_NOVEMBER,
						EmployeeTestConstants.DAY_27, EmployeeTestConstants.HOUR_10, EmployeeTestConstants.MINUTE_0,
						EmployeeTestConstants.SECOND_0))
				.active(true).build();

		validRequest = EmployeeCreateRequest.builder().firstName(EmployeeTestConstants.FIRST_NAME_JUAN)
				.middleName(EmployeeTestConstants.MIDDLE_NAME_CARLOS).lastName(EmployeeTestConstants.LAST_NAME_PEREZ)
				.secondLastName(EmployeeTestConstants.SECOND_LAST_NAME_LOPEZ).age(EmployeeTestConstants.AGE_30)
				.gender(EmployeeTestConstants.GENDER_MALE).birthDate(birthDate)
				.position(EmployeeTestConstants.POSITION_DEVELOPER).active(true).build();

		validUpdate = EmployeeUpdateRequest.builder().firstName(EmployeeTestConstants.FIRST_NAME_JUAN_UPDATED)
				.age(EmployeeTestConstants.AGE_30).gender(EmployeeTestConstants.GENDER_MALE).birthDate(birthDate)
				.position(EmployeeTestConstants.POSITION_SENIOR_DEVELOPER).active(true).build();
	}

	@Test
	void shouldGetAllEmployees_whenRequestOk() throws Exception {
		given(employeeService.findAll()).willReturn(List.of(employeeResponse));

		mockMvc.perform(get(EmployeeTestConstants.EMPLOYEES_BASE_PATH)).andExpect(status().isOk())
				.andExpect(jsonPath(EmployeeTestConstants.JSON_SIZE).value(EmployeeTestConstants.EXPECTED_LIST_SIZE_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ITEM_0_ID).value(EmployeeTestConstants.EMPLOYEE_ID_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ITEM_0_FIRST_NAME)
						.value(EmployeeTestConstants.FIRST_NAME_JUAN));

		verify(employeeService).findAll();
	}

	@Test
	void shouldGetEmployeeById_whenRequestOk() throws Exception {
		given(employeeService.findById(EmployeeTestConstants.EMPLOYEE_ID_1)).willReturn(employeeResponse);

		mockMvc.perform(get(EmployeeTestConstants.EMPLOYEES_BY_ID_PATH, EmployeeTestConstants.EMPLOYEE_ID_1))
				.andExpect(status().isOk())
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ID).value(EmployeeTestConstants.EMPLOYEE_ID_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_FIRST_NAME).value(EmployeeTestConstants.FIRST_NAME_JUAN))
				.andExpect(
						jsonPath(EmployeeTestConstants.JSON_POSITION).value(EmployeeTestConstants.POSITION_DEVELOPER));

		verify(employeeService).findById(EmployeeTestConstants.EMPLOYEE_ID_1);
	}

	@Test
	void shouldCreateEmployees_whenRequestOk() throws Exception {
		List<EmployeeCreateRequest> requests = List.of(validRequest);
		given(employeeService.createEmployees(anyList())).willReturn(List.of(employeeResponse));

		mockMvc.perform(post(EmployeeTestConstants.EMPLOYEES_BASE_PATH).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(requests))).andExpect(status().isCreated())
				.andExpect(jsonPath(EmployeeTestConstants.JSON_SIZE).value(EmployeeTestConstants.EXPECTED_LIST_SIZE_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ITEM_0_ID).value(EmployeeTestConstants.EMPLOYEE_ID_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ITEM_0_FIRST_NAME)
						.value(EmployeeTestConstants.FIRST_NAME_JUAN));

		verify(employeeService).createEmployees(anyList());
	}

	@Test
	void shouldNotCreateEmployees_whenBadRequest() throws Exception {
		mockMvc.perform(post(EmployeeTestConstants.EMPLOYEES_BASE_PATH).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(Collections.emptyList()))).andExpect(status().isBadRequest());

		verify(employeeService, never()).createEmployees(anyList());
	}

	@Test
	void shouldNotCreateEmployees_whenInvalidData() throws Exception {
		EmployeeCreateRequest invalidRequest = EmployeeCreateRequest.builder()
				.firstName(EmployeeTestConstants.EMPTY_STRING).age(EmployeeTestConstants.AGE_INVALID_UNDERAGE).build();

		mockMvc.perform(post(EmployeeTestConstants.EMPLOYEES_BASE_PATH).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(List.of(invalidRequest)))).andExpect(status().isBadRequest());

		verify(employeeService, never()).createEmployees(anyList());
	}

	@Test
	void shouldUpdateEmployee_whenRequestOk() throws Exception {
		given(employeeService.updateEmployee(eq(EmployeeTestConstants.EMPLOYEE_ID_1), any(EmployeeUpdateRequest.class)))
				.willReturn(employeeResponse);

		mockMvc.perform(put(EmployeeTestConstants.EMPLOYEES_BY_ID_PATH, EmployeeTestConstants.EMPLOYEE_ID_1)
				.contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(validUpdate)))
				.andExpect(status().isOk())
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ID).value(EmployeeTestConstants.EMPLOYEE_ID_1));

		verify(employeeService).updateEmployee(eq(EmployeeTestConstants.EMPLOYEE_ID_1),
				any(EmployeeUpdateRequest.class));
	}

	@Test
	void shouldNotUpdateEmployee_whenInvalidData() throws Exception {
		EmployeeUpdateRequest invalidUpdate = EmployeeUpdateRequest.builder()
				.age(EmployeeTestConstants.AGE_INVALID_OVERAGE)
				.birthDate(LocalDate.now().plusDays(EmployeeTestConstants.DAYS_TO_ADD_FUTURE)).build();

		mockMvc.perform(put(EmployeeTestConstants.EMPLOYEES_BY_ID_PATH, EmployeeTestConstants.EMPLOYEE_ID_1)
				.contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(invalidUpdate)))
				.andExpect(status().isBadRequest());

		verify(employeeService, never()).updateEmployee(any(), any());
	}

	@Test
	void shouldDeleteEmployee_whenRequestOk() throws Exception {
		willDoNothing().given(employeeService).deleteEmployee(EmployeeTestConstants.EMPLOYEE_ID_1);

		mockMvc.perform(delete(EmployeeTestConstants.EMPLOYEES_BY_ID_PATH, EmployeeTestConstants.EMPLOYEE_ID_1))
				.andExpect(status().isNoContent());

		verify(employeeService).deleteEmployee(EmployeeTestConstants.EMPLOYEE_ID_1);
	}

	@Test
	void shouldSearchEmployees_whenRequestOk() throws Exception {
		given(employeeService.searchByName(EmployeeTestConstants.FIRST_NAME_JUAN))
				.willReturn(List.of(employeeResponse));

		mockMvc.perform(get(EmployeeTestConstants.EMPLOYEES_SEARCH_PATH).param(EmployeeTestConstants.PARAM_NAME,
				EmployeeTestConstants.FIRST_NAME_JUAN)).andExpect(status().isOk())
				.andExpect(jsonPath(EmployeeTestConstants.JSON_SIZE).value(EmployeeTestConstants.EXPECTED_LIST_SIZE_1))
				.andExpect(jsonPath(EmployeeTestConstants.JSON_ITEM_0_FIRST_NAME)
						.value(EmployeeTestConstants.FIRST_NAME_JUAN));

		verify(employeeService).searchByName(EmployeeTestConstants.FIRST_NAME_JUAN);
	}

	@Test
	void shouldNotSearchEmployees_whenBadRequest() throws Exception {
		mockMvc.perform(get(EmployeeTestConstants.EMPLOYEES_SEARCH_PATH).param(EmployeeTestConstants.PARAM_NAME,
				EmployeeTestConstants.BLANK_STRING)).andExpect(status().isBadRequest());

		verify(employeeService, never()).searchByName(any());
	}
}
