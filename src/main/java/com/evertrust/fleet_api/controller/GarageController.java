package com.evertrust.fleet_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evertrust.fleet_api.dto.request.CreateGarageRequest;
import com.evertrust.fleet_api.dto.request.UpdateGarageRequest;
import com.evertrust.fleet_api.dto.response.GarageResponse;
import com.evertrust.fleet_api.exception.ErrorResponse;
import com.evertrust.fleet_api.service.GarageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/garages")
@Tag(name = "Garage", description = " Manages garages. Each garage is uniquely identified by its `name`.")
@SecurityRequirement(name = "TokenAuthentication")
public class GarageController {

	private final GarageService garageService;

	@PostMapping
	@Operation(summary = "Register a new garage", description = "Creates a new garage."
			, requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateGarageRequest.class))))
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Garage successfully created.", content = @Content(schema = @Schema(implementation = GarageResponse.class))),
			@ApiResponse(responseCode = "404", description = "Referenced car not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "409", description = "Garage already exists or capacity exceeded", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<GarageResponse> createGarage(@Valid @RequestBody CreateGarageRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(garageService.createGarage(request));
	}

	@GetMapping
	@Operation(summary = "List all registered garages", description = "Returns the list of all registered garages.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "List of garages", content = @Content(schema = @Schema(implementation = GarageResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<List<GarageResponse>> listGarages() {

		return ResponseEntity.ok(garageService.getAllGarages());
	}

	@GetMapping("/{name}")
	@Operation(summary = "Get a garage by name", description = "Returns a single garage identified by its name.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Garage found", content = @Content(schema = @Schema(implementation = GarageResponse.class))),
			@ApiResponse(responseCode = "404", description = "Garage not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<GarageResponse> getGarage(@PathVariable String name) {

		return ResponseEntity.ok(garageService.getGarageByName(name));
	}

	@PutMapping("/{name}")
	@Operation(summary = "Update a registered garage", description = "Updates an existing garage."
			, requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = UpdateGarageRequest.class))))
	@ApiResponses({

			@ApiResponse(responseCode = "200", description = "Garage successfully updated", content = @Content(schema = @Schema(implementation = GarageResponse.class))),
			@ApiResponse(responseCode = "404", description = "Garage or referenced car not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "409", description = "Garage capacity exceeded", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<GarageResponse> updateGarage(@PathVariable String name,
			@Valid @RequestBody UpdateGarageRequest request) {

		return ResponseEntity.ok(garageService.updateGarageByName(name, request));
	}

	@DeleteMapping("/{name}")
	@Operation(summary = "Delete a garage", description = "Deletes a garage identified by its name.")
	@ApiResponses({
			@ApiResponse(responseCode = "204", description = "Garage successfully deleted"),
			@ApiResponse(responseCode = "404", description = "Garage not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<Void> deleteGarage(@PathVariable String name) {

		garageService.deleteGarageByName(name);

		return ResponseEntity.noContent().build();
	}
}
