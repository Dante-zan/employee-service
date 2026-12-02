package com.invex.employees.controller;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.dto.PageResponse;
import com.invex.employees.service.EmployeeService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Validated
@RestController
@RequestMapping(EmployeeConstants.BASE_PATH)
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {

	private final EmployeeService employeeService;

	@GetMapping(value = EmployeeConstants.GETALL_PATH, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<PageResponse<EmployeeResponse>> getAllEmployees(
			@PageableDefault(page = EmployeeConstants.ZERO, size = EmployeeConstants.TEN) Pageable pageable) {
		return ResponseEntity.ok(employeeService.findAll(pageable));
	}

	@GetMapping(value = EmployeeConstants.GET_PATH, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<EmployeeResponse> getEmployeeById(
			@PathVariable @NotNull(message = EmployeeConstants.THE_ID_CANNOT_BE_EMPTY) Long id) {
		return ResponseEntity.ok(employeeService.findById(id));
	}

	@PostMapping(value = EmployeeConstants.CREATE_PATH, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<EmployeeResponse>> createEmployees(
			@RequestBody @NotEmpty(message = EmployeeConstants.EMPLOYEE_LIST_NOT_EMPTY_MESSAGE) List<@Valid EmployeeCreateRequest> createRequest) {
		log.debug(EmployeeConstants.EMPLOYEE_LOG, createRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployees(createRequest));
	}

	@PutMapping(value = EmployeeConstants.UPDATE_PATH, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<EmployeeResponse> updateEmployee(
			@PathVariable @NotNull(message = EmployeeConstants.THE_ID_CANNOT_BE_EMPTY) Long id,
			@RequestBody @Valid EmployeeUpdateRequest updateRequest) {
		return ResponseEntity.ok(employeeService.updateEmployee(id, updateRequest));
	}

	@DeleteMapping(EmployeeConstants.DELETE_PATH)
	public ResponseEntity<Void> deleteEmployee(
			@PathVariable @NotNull(message = EmployeeConstants.THE_ID_CANNOT_BE_EMPTY) Long id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping(value = EmployeeConstants.SEARCH_PATH, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<EmployeeResponse>> searchEmployees(
			@RequestParam @NotBlank(message = EmployeeConstants.SEARCH_NAME_REQUIRED_MESSAGE) String name) {
		return ResponseEntity.ok(employeeService.searchByName(name));
	}
}