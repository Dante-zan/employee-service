package com.invex.employees.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.dto.PageResponse;
import com.invex.employees.exception.EmployeeNotFoundException;
import com.invex.employees.mapper.EmployeeMapper;
import com.invex.employees.model.Employee;
import com.invex.employees.repository.EmployeeRepository;
import com.invex.employees.service.EmployeeService;
import com.invex.employees.validation.ValidateUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	private final EmployeeMapper mapper;

	@Override
	@Transactional(readOnly = true)
	public PageResponse<EmployeeResponse> findAll(Pageable pageable) {
		log.info(EmployeeConstants.FIND_ALL_LOG);
		Page<EmployeeResponse> page = repository.findAll(pageable).map(mapper::convertToResponse);
		return PageResponse.from(page);

	}

	@Override
	@Transactional(readOnly = true)
	public EmployeeResponse findById(Long id) {
		log.info(EmployeeConstants.FIND_BY_ID_LOG, id);
		return repository.findById(id).map(mapper::convertToResponse).orElseThrow(
				() -> new EmployeeNotFoundException(EmployeeConstants.EMPLOYEE_NOT_FOUND.concat(String.valueOf(id))));
	}

	@Override
	@Transactional
	public List<EmployeeResponse> createEmployees(List<EmployeeCreateRequest> createRequest) {
		log.info(EmployeeConstants.CREATE_EMPLOYEES_LOG, createRequest.size());
		List<Employee> employees = createRequest.stream().map(mapper::convertToEntity).toList();
		return repository.saveAll(employees).stream().map(mapper::convertToResponse).toList();
	}

	@Override
	@Transactional
	public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest updateRequest) {
		log.info(EmployeeConstants.UPDATE_EMPLOYEE_LOG, id);
		Employee employee = getEmployeeOrThrow(id);
		mapper.updateEntityFromDto(updateRequest, employee);
		ValidateUtil.validateAgeConsistency(employee.getAge(), employee.getBirthDate());
		return mapper.convertToResponse(employee);
	}

	@Override
	@Transactional
	public void deleteEmployee(Long id) {
		log.info(EmployeeConstants.DELETE_EMPLOYEE_LOG, id);
		Employee employee = getEmployeeOrThrow(id);
		repository.delete(employee);
	}

	@Override
	@Transactional(readOnly = true)
	public List<EmployeeResponse> searchByName(String name) {
		log.info(EmployeeConstants.SEARCH_BY_NAME_LOG, name);
		return repository.searchByName(name).stream().map(mapper::convertToResponse).toList();
	}

	private Employee getEmployeeOrThrow(Long id) {
		return repository.findById(id).orElseThrow(
				() -> new EmployeeNotFoundException(EmployeeConstants.EMPLOYEE_NOT_FOUND.concat(String.valueOf(id))));
	}

}