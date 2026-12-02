package com.invex.employees.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EmployeeConstants {

	public static final String BASE_PATH = "${api.employees.base-path}";
	public static final String SEARCH_PATH = "${api.employees.search}";
	public static final String CREATE_PATH = "${api.employees.create}";
	public static final String UPDATE_PATH = "${api.employees.update}";
	public static final String DELETE_PATH = "${api.employees.delete}";
	public static final String GET_PATH = "${api.employees.getId}";
	public static final String GETALL_PATH = "${api.employees.getAll}";
	public static final String DATE_FORMAT = "dd-MM-yyyy";
	public static final String TIMESTAMP_FORMAT = "dd-MM-yyyy HH:mm:ss";
	public static final String EMPLOYEE_NOT_FOUND = "Employee not found with ID: ";
	public static final String EMPLOYEE_NAME_NOT_FOUND = "Employee not found with name: ";
	public static final String INVALID_GENDER_REGEX = "^(MASCULINO|FEMENINO|OTRO)$";

	public static final String EMPLOYEES_TABLE = "employees";
	public static final String FIRST_NAME_COLUMN = "first_name";
	public static final String MIDDLE_NAME_COLUMN = "middle_name";
	public static final String LAST_NAME_COLUMN = "last_name";
	public static final String SECOND_LAST_NAME_COLUMN = "second_last_name";
	public static final String BIRTH_DATE_COLUMN = "birth_date";
	public static final String CREATED_AT_COLUMN = "created_at";
	public static final String IDX_EMPLOYEE_NAME = "idx_employee_name";
	public static final String FIRST_NAME_LAST_NAME = "first_name, last_name";

	public static final String THE_ID_CANNOT_BE_EMPTY = "The ID cannot be empty";
	public static final String PARAM_MUST_BE_NUMERIC = "The parameter '%s' with value '%s' must be of a numeric type";
	public static final String QUERY_PARAMETER_REQUIRED = "The query parameter '%s' is required.";
	public static final int TEN = 10;
	public static final int ZERO = 0;
	
	public static final String FIRST_NAME_SIZE = "First name must not exceed 50 characters";
	public static final String MIDDLE_NAME_SIZE = "Middle name must not exceed 50 characters";
	public static final String LAST_NAME_SIZE = "Last name must not exceed 50 characters";
	public static final String SECOND_LAST_NAME_SIZE = "Second last name must not exceed 50 characters";
	public static final String POSITION_SIZE = "Job position must not exceed 100 characters";

	public static final String EMPLOYEE_LIST_NOT_EMPTY_MESSAGE = "The employee list cannot be empty";
	public static final String SEARCH_NAME_REQUIRED_MESSAGE = "The 'name' parameter is required";

	public static final String SEARCH_BY_NAME_PARAM = "name";
	public static final String SEARCH_BY_NAME_QUERY = "SELECT e FROM Employee e WHERE "
			+ "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR "
			+ "LOWER(COALESCE(e.middleName, '')) LIKE LOWER(CONCAT('%', :name, '%')) OR "
			+ "LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%')) OR "
			+ "LOWER(e.secondLastName) LIKE LOWER(CONCAT('%', :name, '%'))";

	public static final String FIRST_NAME_REQUIRED_MESSAGE = "The first name is required";
	public static final String LAST_NAME_REQUIRED_MESSAGE = "The last name is required";
	public static final String SECOND_LAST_NAME_REQUIRED_MESSAGE = "The second last name is required";
	public static final String AGE_REQUIRED_MESSAGE = "The age is required";
	public static final String AGE_MINIMUM_MESSAGE = "The minimum age is 18";
	public static final String AGE_MAXIMUM_MESSAGE = "The maximum age is 100";
	public static final String GENDER_REQUIRED_MESSAGE = "The gender is required";
	public static final String GENDER_INVALID_WITH_VALUES_MESSAGE = "Invalid gender. Allowed values: MASCULINO, FEMENINO, OTRO";
	public static final String BIRTH_DATE_REQUIRED_MESSAGE = "The birth date is required";
	public static final String BIRTH_DATE_PAST_MESSAGE = "The birth date must be in the past";
	public static final String POSITION_REQUIRED_MESSAGE = "The position is required";

	public static final String NOT_FOUND_ERROR = "Not Found";
	public static final String VALIDATION_ERROR = "Validation Error";
	public static final String INVALID_DATA_MESSAGE = "Invalid input data";
	public static final String MALFORMED_JSON_ERROR = "Malformed JSON";
	public static final String MALFORMED_JSON_MESSAGE = "Invalid JSON or date format (use dd-MM-yyyy)";
	public static final String INTERNAL_SERVER_ERROR = "Internal Server Error";
	public static final String INTERNAL_SERVER_ERROR_MESSAGE = "An unexpected error occurred";
	public static final String NOT_FOUND_LOG = "Resource not found: {}";
	public static final String VALIDATION_LOG = "Validation Error";
	public static final String MALFORMED_JSON_LOG = "Malformed JSON";
	public static final String INTERNAL_SERVER_ERROR_LOG = "Unexpected internal error";
	public static final String FIELD_ERROR_SEPARATOR = ": ";

	public static final String HEADER_LOG_NAME = "headers";
	public static final String AUTHORIZATION_HEADER = "authorization";
	public static final String HEADER_SEPARATOR = "=";
	public static final String HEADER_LIST_SEPARATOR = " | ";
	public static final String INCOMING_REQUEST_LOG = "Incoming Request: [{} {}] | Headers: [{}]";

	public static final String ACTUATOR_PATH = "/actuator/**";
	public static final String H2_CONSOLE_PATH = "/h2-console/**";

	public static final String FIND_ALL_LOG = "Fetching complete employee list";
	public static final String FIND_BY_ID_LOG = "Searching for employee with ID: {}";
	public static final String CREATE_EMPLOYEES_LOG = "Creating {} employee(s)";
	public static final String EMPLOYEE_LOG = "Employees Request {} ";
	public static final String UPDATE_EMPLOYEE_LOG = "Updating employee with ID: {}";
	public static final String DELETE_EMPLOYEE_LOG = "Deleting employee with ID: {}";
	public static final String SEARCH_BY_NAME_LOG = "Searching employees by name match: {}";

	public static final String AUTHORIZATION = "authorization";
	public static final String LOG_AGE_BIRTHDATE = "The age does not match the provided date of birth.";
	public static final String AGE = "age";
	public static final String AGE_NOT_MATCH_DATE_BIRTH = "The age (%d) does not match the date of birth (%s). Expected age: %d";
	public static final String UPD_AGE_NOT_MATCH_DATE_BIRTH = "Inconsistency after update, age (%d) does not match date of birth (%s). Expected age: %d";

	public static final String CIRCUIT_BREAKER_OPEN_LOG = "Circuit breaker is OPEN, rejecting request";
	public static final String DATABASE_ERROR_LOG = "Database access error occurred";
	public static final String SERVICE_UNAVAILABLE_ERROR = "Service Unavailable";
	public static final String SERVICE_UNAVAILABLE_MESSAGE = "The service is temporarily unavailable. Please try again later.";
	public static final String DATABASE_ERROR_MESSAGE = "Communication error with the database.";
}