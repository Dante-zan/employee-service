package com.invex.employees.mapper;

import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.invex.employees.dto.EmployeeCreateRequest;
import com.invex.employees.dto.EmployeeResponse;
import com.invex.employees.dto.EmployeeUpdateRequest;
import com.invex.employees.model.Employee;

@Component
public class EmployeeMapper {

	public Employee convertToEntity(EmployeeCreateRequest employee) {
		return Employee.builder().firstName(employee.getFirstName()).middleName(employee.getMiddleName())
				.lastName(employee.getLastName()).secondLastName(employee.getSecondLastName()).age(employee.getAge())
				.gender(employee.getGender()).birthDate(employee.getBirthDate())
				.position(employee.getPosition()).active(Optional.ofNullable(employee.getActive()).orElse(true))
				.build();
	}

	public EmployeeResponse convertToResponse(Employee employee) {
		return EmployeeResponse.builder().id(employee.getId()).firstName(employee.getFirstName())
				.middleName(employee.getMiddleName()).lastName(employee.getLastName())
				.secondLastName(employee.getSecondLastName()).age(employee.getAge()).gender(employee.getGender())
				.birthDate(employee.getBirthDate()).position(employee.getPosition()).createdAt(employee.getCreatedAt())
				.active(employee.getActive()).build();
	}

	public void updateEntityFromDto(EmployeeUpdateRequest employeeDto, Employee employeeEntity) {
		Optional.ofNullable(employeeDto.getFirstName()).filter(StringUtils::hasText)
				.ifPresent(employeeEntity::setFirstName);
		Optional.ofNullable(employeeDto.getMiddleName()).ifPresent(employeeEntity::setMiddleName);
		Optional.ofNullable(employeeDto.getLastName()).filter(StringUtils::hasText)
				.ifPresent(employeeEntity::setLastName);
		Optional.ofNullable(employeeDto.getSecondLastName()).filter(StringUtils::hasText)
				.ifPresent(employeeEntity::setSecondLastName);
		Optional.ofNullable(employeeDto.getAge()).ifPresent(employeeEntity::setAge);
		Optional.ofNullable(employeeDto.getGender()).filter(StringUtils::hasText).ifPresent(employeeEntity::setGender);
		Optional.ofNullable(employeeDto.getBirthDate()).ifPresent(employeeEntity::setBirthDate);
		Optional.ofNullable(employeeDto.getPosition()).filter(StringUtils::hasText)
				.ifPresent(employeeEntity::setPosition);
		Optional.ofNullable(employeeDto.getActive()).ifPresent(employeeEntity::setActive);
	}

}
