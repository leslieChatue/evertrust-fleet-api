package com.evertrust.fleet_api.exception;

import org.springframework.http.HttpStatus;

import lombok.Builder;


@Builder
public record ErrorResponse (HttpStatus status, String title, String detail, String errorType, String instance) {
	
}
