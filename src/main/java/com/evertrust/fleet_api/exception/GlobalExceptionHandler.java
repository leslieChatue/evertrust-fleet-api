package com.evertrust.fleet_api.exception;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Global exception handler for the Fleet API application.
 * This class handles various exceptions and returns appropriate HTTP responses with detailed error information.
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	// ==========================================================
	// Car Exceptions
	// ==========================================================

	@ExceptionHandler(CarNotFoundException.class)
	public ProblemDetail handleCarNotFound(CarNotFoundException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.NOT_FOUND, "Car not found", exception.getMessage(), ErrorType.CAR_NOT_FOUND.name(),request.getRequestURI());
	}

	@ExceptionHandler(CarAlreadyExistsException.class)
	public ProblemDetail handleCarAlreadyExists(CarAlreadyExistsException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.CONFLICT, "Car already exists", exception.getMessage(), ErrorType.CAR_ALREADY_EXISTS.name(),request.getRequestURI());
	}

	@ExceptionHandler(CarAlreadyUsedException.class)
	public ProblemDetail handleCarAlreadyUsed(CarAlreadyUsedException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.CONFLICT, "Car already used in garage", exception.getMessage(),
				ErrorType.CAR_ALREADY_USED.name(),request.getRequestURI());
	}

	// ==========================================================
	// Garage Exceptions
	// ==========================================================

	@ExceptionHandler(GarageNotFoundException.class)
	public ProblemDetail handleGarageNotFound(GarageNotFoundException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.NOT_FOUND, "Garage not found", exception.getMessage(), ErrorType.GARAGE_NOT_FOUND.name(),request.getRequestURI());
	}

	@ExceptionHandler(GarageAlreadyExistsException.class)
	public ProblemDetail handleGarageAlreadyExists(GarageAlreadyExistsException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.CONFLICT, "Garage already exists", exception.getMessage(),
				ErrorType.GARAGE_ALREADY_EXISTS.name(),request.getRequestURI());
	}

	@ExceptionHandler(GarageCapacityExceededException.class)
	public ProblemDetail handleGarageCapacityExceeded(GarageCapacityExceededException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.CONFLICT, "Garage capacity exceeded", exception.getMessage(),
				ErrorType.GARAGE_FULL.name(),request.getRequestURI());
	}

	// ==========================================================
	// Token Exceptions
	// ==========================================================

	@ExceptionHandler(InvalidTokenException.class)
	public ProblemDetail handleInvalidToken(InvalidTokenException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.UNAUTHORIZED, "Invalid token", exception.getMessage(), ErrorType.INVALID_TOKEN.name(),request.getRequestURI());
	}

	@ExceptionHandler(TokenNotFoundException.class)
	public ProblemDetail handleTokenNotFound(TokenNotFoundException exception,HttpServletRequest request) {
		return buildProblem(HttpStatus.NOT_FOUND, "Token not found", exception.getMessage(), ErrorType.TOKEN_EXPIRED.name(),request.getRequestURI());
	}

	// ==========================================================
	// Validation Exceptions
	// ==========================================================

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ProblemDetail handleValidationException(MethodArgumentNotValidException exception ,HttpServletRequest request) {

		ProblemDetail problem = buildProblem(HttpStatus.BAD_REQUEST, "Validation failed",
				"One or more request fields are invalid.", ErrorType.VALIDATION_ERROR.name(),request.getRequestURI());
		Map<String, String> errors = new HashMap<>();

		exception.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

		problem.setProperty("errors", errors);

		return problem;
	}

	// ==========================================================
	// Unexpected Exceptions
	// ==========================================================

	@ExceptionHandler(Exception.class)
	public ProblemDetail handleUnexpectedException(Exception exception,HttpServletRequest request) {

		LOGGER.error("Unexpected exception", exception);

		return buildProblem(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "An unexpected error occurred.",
				ErrorType.INTERNAL_SERVER_ERROR.name(),request.getRequestURI());
	}

	// ==========================================================
	// Helper Method
	// ==========================================================

	private ProblemDetail buildProblem(HttpStatus status, String title, String detail, String errorType,String url) {

		ProblemDetail problem = ProblemDetail.forStatus(status);

		problem.setTitle(title);

		problem.setDetail(detail);
		
		problem.setInstance(URI.create(url));

		problem.setType(URI.create("http://fleet-api/errors/" + errorType));

		return problem;
	}

}