package com.evertrust.fleet_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evertrust.fleet_api.dto.response.TokenResponse;
import com.evertrust.fleet_api.exception.ErrorResponse;
import com.evertrust.fleet_api.service.TokenService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tokens")
@Tag(name = "Token", description = "Manages authentication tokens")
public class TokenController {

	private final TokenService tokenService;

	@PostMapping
	@Operation(summary = "Create a token", description = "Generates a new authentication token")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Token successfully created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TokenResponse.class))),
		@ApiResponse(responseCode = "409", description = "Token Already exists", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<TokenResponse> createToken() {

		TokenResponse response = tokenService.createToken();

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{token}")
	@Operation(summary = "Check token validity", description = "Returns the expiration date of the token if it is still valid.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Token successfully created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TokenResponse.class))),
		@ApiResponse(responseCode = "404", description = "Token not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "403", description = "Token expired", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "409", description = "Token invalid", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<TokenResponse> checkToken( @PathVariable String token) {

		TokenResponse response = tokenService.checkToken(token);

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{token}")
	@Operation(summary = "Delete a token", description = "Deletes the given token. Once deleted, the token can no longer be used for authentication.")
	@ApiResponses({
		@ApiResponse(responseCode = "204", description = "Token successfully deleted"),
		@ApiResponse(responseCode = "404", description = "Token not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "403", description = "Token expired", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "409", description = "Token invalid", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<Void> deleteToken(@PathVariable String token) {

		tokenService.deleteTokenBy(token);

		return ResponseEntity.noContent().build();
	}
}
