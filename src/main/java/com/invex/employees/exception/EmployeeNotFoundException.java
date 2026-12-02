package com.invex.employees.exception;

public class EmployeeNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 7634476895329137482L;

	public EmployeeNotFoundException(String message) {
		super(message);
	}
}
