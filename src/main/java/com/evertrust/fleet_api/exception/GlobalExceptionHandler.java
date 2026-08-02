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
	public ProblemDetail handleCarNotFound(CarNotFoundException exception) {
		return buildProblem(HttpStatus.NOT_FOUND, "Car not found", exception.getMessage(), ErrorType.CAR_NOT_FOUND.name());
	}

	@ExceptionHandler(CarAlreadyExistsException.class)
	public ProblemDetail handleCarAlreadyExists(CarAlreadyExistsException exception) {
		return buildProblem(HttpStatus.CONFLICT, "Car already exists", exception.getMessage(), ErrorType.CAR_ALREADY_EXISTS.name());
	}

	@ExceptionHandler(CarAlreadyUsedException.class)
	public ProblemDetail handleCarAlreadyUsed(CarAlreadyUsedException exception) {
		return buildProblem(HttpStatus.CONFLICT, "Car already used in garage", exception.getMessage(),
				ErrorType.CAR_ALREADY_USED.name());
	}

	// ==========================================================
	// Garage Exceptions
	// ==========================================================

	@ExceptionHandler(GarageNotFoundException.class)
	public ProblemDetail handleGarageNotFound(GarageNotFoundException exception) {
		return buildProblem(HttpStatus.NOT_FOUND, "Garage not found", exception.getMessage(), ErrorType.GARAGE_NOT_FOUND.name());
	}

	@ExceptionHandler(GarageAlreadyExistsException.class)
	public ProblemDetail handleGarageAlreadyExists(GarageAlreadyExistsException exception) {
		return buildProblem(HttpStatus.CONFLICT, "Garage already exists", exception.getMessage(),
				ErrorType.GARAGE_ALREADY_EXISTS.name());
	}

	@ExceptionHandler(GarageCapacityExceededException.class)
	public ProblemDetail handleGarageCapacityExceeded(GarageCapacityExceededException exception) {
		return buildProblem(HttpStatus.CONFLICT, "Garage capacity exceeded", exception.getMessage(),
				ErrorType.GARAGE_FULL.name());
	}

	// ==========================================================
	// Token Exceptions
	// ==========================================================

	@ExceptionHandler(InvalidTokenException.class)
	public ProblemDetail handleInvalidToken(InvalidTokenException exception) {
		return buildProblem(HttpStatus.UNAUTHORIZED, "Invalid token", exception.getMessage(), ErrorType.INVALID_TOKEN.name());
	}

	@ExceptionHandler(TokenNotFoundException.class)
	public ProblemDetail handleTokenNotFound(TokenNotFoundException exception) {
		return buildProblem(HttpStatus.NOT_FOUND, "Token not found", exception.getMessage(), ErrorType.TOKEN_EXPIRED.name());
	}

	// ==========================================================
	// Validation Exceptions
	// ==========================================================

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ProblemDetail handleValidationException(MethodArgumentNotValidException exception) {

		ProblemDetail problem = buildProblem(HttpStatus.BAD_REQUEST, "Validation failed",
				"One or more request fields are invalid.", ErrorType.VALIDATION_ERROR.name());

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
	public ProblemDetail handleUnexpectedException(Exception exception) {

		LOGGER.error("Unexpected exception", exception);

		return buildProblem(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "An unexpected error occurred.",
				ErrorType.INTERNAL_SERVER_ERROR.name());
	}

	// ==========================================================
	// Helper Method
	// ==========================================================

	private ProblemDetail buildProblem(HttpStatus status, String title, String detail, String errorType) {

		ProblemDetail problem = ProblemDetail.forStatus(status);

		problem.setTitle(title);

		problem.setDetail(detail);

		problem.setType(URI.create("http://fleet-api/errors/" + errorType));

		return problem;
	}

}