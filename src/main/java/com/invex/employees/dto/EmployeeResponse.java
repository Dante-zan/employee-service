package com.invex.employees.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.invex.employees.constant.EmployeeConstants;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeResponse extends BaseEmployeeDto {

	private Long id;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = EmployeeConstants.TIMESTAMP_FORMAT)
	private LocalDateTime createdAt;

}
