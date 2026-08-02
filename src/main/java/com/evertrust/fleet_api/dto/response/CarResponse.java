package com.evertrust.fleet_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * CarResponse is a Data Transfer Object (DTO) that represents the response structure for a registered car.
 * It contains essential information about the car, including its unique number plate, model, color, and serial number.
 * This class is used to transfer car data between the server and clients in a structured format.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "CarResponse", description = "Representation of a registered car")
public class CarResponse {

	@JsonProperty("numberPlate")
	@Schema(description = "Unique identifier of the car", example = "AQ-335-JX", requiredMode = Schema.RequiredMode.REQUIRED)
	private String numberPlate;

	@JsonProperty("model")
	@Schema(description = "Car model name", example = "CLIO 3", requiredMode = Schema.RequiredMode.REQUIRED)
	private String model;

	@JsonProperty("color")
	@Schema(description = "Car color. Not returned if never defined.", example = "green")
	private String color;

	@JsonProperty("serial")
	@Schema(description = "Car serial number. Not returned if never defined.", example = "AFIHZFHUAHFAJBDFHVFEJA")
	private String serial;

}