package com.invex.employees.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.invex.employees.constant.EmployeeConstants;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = EmployeeConstants.EMPLOYEES_TABLE, indexes = {
		@Index(name = EmployeeConstants.IDX_EMPLOYEE_NAME, columnList = EmployeeConstants.FIRST_NAME_LAST_NAME) })
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = EmployeeConstants.FIRST_NAME_COLUMN, nullable = false, length = 50)
	private String firstName;

	@Column(name = EmployeeConstants.MIDDLE_NAME_COLUMN, length = 50)
	private String middleName;

	@Column(name = EmployeeConstants.LAST_NAME_COLUMN, nullable = false, length = 50)
	private String lastName;

	@Column(name = EmployeeConstants.SECOND_LAST_NAME_COLUMN, nullable = false, length = 50)
	private String secondLastName;

	@Column(nullable = false)
	private Integer age;

	@Column(nullable = false)
	private String gender;

	@Column(name = EmployeeConstants.BIRTH_DATE_COLUMN, nullable = false)
	private LocalDate birthDate;

	@Column(nullable = false, length = 100)
	private String position;

	@CreationTimestamp
	@Column(name = EmployeeConstants.CREATED_AT_COLUMN, nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private Boolean active;
}