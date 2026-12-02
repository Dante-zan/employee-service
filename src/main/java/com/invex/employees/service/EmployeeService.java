package com.invex.employees.service;

import java.util.List;

import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;

public interface EmployeeService {
	
	List<EmployeeResponse> findAll();

	EmployeeResponse findById(Long id);

	List<EmployeeResponse> createEmployees(List<EmployeeCreateRequest> requests);

	EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);

	void deleteEmployee(Long id);

	List<EmployeeResponse> searchByName(String name);
}
