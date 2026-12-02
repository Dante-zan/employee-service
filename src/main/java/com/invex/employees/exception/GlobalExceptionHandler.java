package com.invex.employees.exception;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.invex.employees.constant.EmployeeConstants;
import com.invex.employees.dto.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(EmployeeNotFoundException ex, HttpServletRequest request) {
		log.error(EmployeeConstants.NOT_FOUND_LOG, ex);
		return buildResponse(HttpStatus.NOT_FOUND, EmployeeConstants.NOT_FOUND_ERROR, ex.getMessage(),
				request.getRequestURI(), null);
	}

	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ErrorResponse> handleNoResourceFound(NoResourceFoundException ex,
			HttpServletRequest request) {
		log.error(EmployeeConstants.NOT_FOUND_LOG, ex);
		return buildResponse(HttpStatus.NOT_FOUND, EmployeeConstants.NOT_FOUND_ERROR, ex.getMessage(),
				request.getRequestURI(), null);
	}

	@ExceptionHandler(InvalidEmployeeDataException.class)
	public ResponseEntity<ErrorResponse> handleInvalidData(InvalidEmployeeDataException ex,
			HttpServletRequest request) {
		log.warn(EmployeeConstants.INVALID_DATA_MESSAGE, ex);
		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.VALIDATION_ERROR, ex.getMessage(),
				request.getRequestURI(), null);
	}

	@ExceptionHandler({ MethodArgumentNotValidException.class })
	public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex,
			HttpServletRequest request) {
		log.error(EmployeeConstants.VALIDATION_LOG, ex);
		List<String> details = ex.getBindingResult().getFieldErrors().stream().map(
				err -> err.getField().concat(EmployeeConstants.FIELD_ERROR_SEPARATOR).concat(err.getDefaultMessage()))
				.toList();

		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.VALIDATION_ERROR,
				EmployeeConstants.INVALID_DATA_MESSAGE, request.getRequestURI(), details);
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex,
			HttpServletRequest request) {
		log.error(EmployeeConstants.VALIDATION_LOG, ex);
		String detail = String.format(EmployeeConstants.PARAM_MUST_BE_NUMERIC, ex.getName(), ex.getValue());

		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.VALIDATION_ERROR,
				EmployeeConstants.INVALID_DATA_MESSAGE, request.getRequestURI(), List.of(detail));
	}

	@ExceptionHandler({ ConstraintViolationException.class })
	public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex,
			HttpServletRequest request) {
		log.error(EmployeeConstants.VALIDATION_LOG, ex);
		List<String> details = ex.getConstraintViolations().stream().map(v -> v.getPropertyPath().toString()
				.concat(EmployeeConstants.FIELD_ERROR_SEPARATOR).concat(v.getMessage())).toList();

		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.VALIDATION_ERROR,
				EmployeeConstants.INVALID_DATA_MESSAGE, request.getRequestURI(), details);
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorResponse> handleMissingServletRequestParameter(
			MissingServletRequestParameterException ex, HttpServletRequest request) {

		String detail = String.format(EmployeeConstants.QUERY_PARAMETER_REQUIRED, ex.getParameterName());

		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.VALIDATION_ERROR,
				EmployeeConstants.INVALID_DATA_MESSAGE, request.getRequestURI(), List.of(detail));
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleMalformedJson(HttpMessageNotReadableException ex,
			HttpServletRequest request) {
		log.error(EmployeeConstants.MALFORMED_JSON_LOG, ex);
		return buildResponse(HttpStatus.BAD_REQUEST, EmployeeConstants.MALFORMED_JSON_ERROR,
				EmployeeConstants.MALFORMED_JSON_MESSAGE, request.getRequestURI(), null);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, HttpServletRequest request) {
		log.error(EmployeeConstants.INTERNAL_SERVER_ERROR_LOG, ex);
		return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, EmployeeConstants.INTERNAL_SERVER_ERROR,
				EmployeeConstants.INTERNAL_SERVER_ERROR_MESSAGE, request.getRequestURI(), null);
	}

	private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String error, String message, String path,
			List<String> details) {
		return ResponseEntity.status(status)
				.body(ErrorResponse.builder().timestamp(LocalDateTime.now(ZoneId.systemDefault()))
						.status(status.value()).error(error).message(message).path(path).details(details).build());
	}
}