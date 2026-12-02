package com.invex.employees.config;

import java.io.IOException;
import java.util.Collections;
import java.util.stream.Collectors;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.invex.employees.constant.EmployeeConstants;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class HeaderLoggingFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		try {
			String headers = Collections.list(request.getHeaderNames()).stream()
					.filter(h -> !h.equalsIgnoreCase(EmployeeConstants.AUTHORIZATION)).map(headerName -> {
						return headerName.concat(EmployeeConstants.HEADER_SEPARATOR)
								.concat(request.getHeader(headerName));
					}).collect(Collectors.joining(EmployeeConstants.HEADER_LIST_SEPARATOR));

			MDC.put(EmployeeConstants.HEADER_LOG_NAME, headers);

			log.info(EmployeeConstants.INCOMING_REQUEST_LOG, request.getMethod(), request.getRequestURI(), headers);

			filterChain.doFilter(request, response);
		} finally {
			MDC.remove(EmployeeConstants.HEADER_LOG_NAME);
		}
	}
}