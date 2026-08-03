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

import com.evertrust.fleet_api.dto.request.CreateCarRequest;
import com.evertrust.fleet_api.dto.request.UpdateCarRequest;
import com.evertrust.fleet_api.dto.response.CarResponse;
import com.evertrust.fleet_api.exception.ErrorResponse;
import com.evertrust.fleet_api.service.CarService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cars")
@Tag(name = "Car", description = "Manages registered cars")
@SecurityRequirement(name = "TokenAuthentication")
public class CarController {

	private final CarService carService;

	@PostMapping
	@Operation(summary = "Register a new car", description = "Creates a new car identified by its `numberplate`. The numberplate must be unique.\r\n"
			+ "", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateCarRequest.class))))
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Car successfully created.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarResponse.class))),
			@ApiResponse(responseCode = "409", description = "Car already exists", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<CarResponse> createCar(@Valid @RequestBody CreateCarRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(carService.createCar(request));
	}

	@GetMapping
	@Operation(summary = "List all registered cars", description = "Returns the list of all registered cars.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "List of cars", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarResponse.class))),
			@ApiResponse(responseCode = "404", description = "Car not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<List<CarResponse>> listCars() {

		return ResponseEntity.ok(carService.getAllCars());
	}

	@GetMapping("/{numberplate}")
	@Operation(summary = "Get a car by numberplate", description = " Returns a single car identified by its numberplate.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Car found.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<CarResponse> getCar(@PathVariable String numberplate) {

		return ResponseEntity.ok(carService.getCarByNumberPlate(numberplate));
	}

	@PutMapping("/{numberplate}")
	@Operation(summary = "Update a registered car", description = "Updates an existing car. All fields including optional ones can be set.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = UpdateCarRequest.class))))
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Car successfully updated.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarResponse.class))),
			@ApiResponse(responseCode = "404", description = "Car not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "409", description = "Car already exists", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<CarResponse> updateCar(@PathVariable String numberplate,
			@Valid @RequestBody UpdateCarRequest request) {

		return ResponseEntity.ok(carService.updateCarByNumberPlate(numberplate, request));
	}

	@DeleteMapping("/{numberplate}")
	@Operation(summary = "Delete a car", description = " Deletes a car identified by its numberplate.")
	@ApiResponses({
			@ApiResponse(responseCode = "204", description = "Car successfully deleted."),
			@ApiResponse(responseCode = "404", description = "Car not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Internal error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))) })
	public ResponseEntity<Void> deleteCar(@PathVariable String numberplate) {

		carService.deleteCarByNumberPlate(numberplate);

		return ResponseEntity.noContent().build();
	}
}
