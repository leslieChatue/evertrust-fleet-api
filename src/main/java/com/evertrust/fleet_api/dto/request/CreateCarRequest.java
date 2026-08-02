package com.evertrust.fleet_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request payload used to register a new car.
 * This class contains the necessary information to create a new car, including its unique numberplate,
 * model, color, and serial number.
 */

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(name = "CreateCarRequest", description = "Request payload used to register a new car")
public class CreateCarRequest {

	@Schema(description = "Unique identifier of the car", example = "AQ-335-JX", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "Numberplate is required")
	private String numberPlate;
	
	@Schema(description = "Model name of the car", example = "CLIO 3", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "Model is required")
	private String model;
	
	@Schema(description = "Color of the car. Absent if never set", example = "green")
	private String color;
	
	@Schema(description = " Serial number of the car. Absent if never set", example = "AFIHZFHUAHFAJBDFHVFEJA")
	private String serial;
}
