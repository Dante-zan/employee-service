package com.invex.employees.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.invex.employees.constant.EmployeeConstants;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = EmployeeConstants.TIMESTAMP_FORMAT)
	private LocalDateTime timestamp;
	private int status;
	private String error;
	private String message;
	private String path;
	private List<String> details;
}