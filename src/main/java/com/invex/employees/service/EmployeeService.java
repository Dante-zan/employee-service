package com.invex.employees.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.dto.PageResponse;

public interface EmployeeService {

	PageResponse<EmployeeResponse> findAll(Pageable pageable);

	EmployeeResponse findById(Long id);

	List<EmployeeResponse> createEmployees(List<EmployeeCreateRequest> requests);

	EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);

	void deleteEmployee(Long id);

	List<EmployeeResponse> searchByName(String name);
}
