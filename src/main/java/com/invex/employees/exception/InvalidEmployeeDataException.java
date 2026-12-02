package com.invex.employees.exception;

public class InvalidEmployeeDataException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5066277595568149147L;

	public InvalidEmployeeDataException(String message) {
		super(message);
	}
	
}
