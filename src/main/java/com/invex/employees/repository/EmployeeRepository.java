package com.invex.employees.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	@Query(EmployeeConstants.SEARCH_BY_NAME_QUERY)
	List<Employee> searchByName(@Param(EmployeeConstants.SEARCH_BY_NAME_PARAM) String name);
}