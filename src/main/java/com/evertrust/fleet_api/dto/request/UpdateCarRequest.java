package com.evertrust.fleet_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
/**
 * Request payload used to update an existing car.
 * This class contains the fields that can be updated for a car, including model, color, and serial number.
 * The numberplate is not included in this request as it is considered immutable once the car is registered.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "UpdateCarRequest", description = "Request payload used to update an existing car")
public class UpdateCarRequest {
	@Schema(description = "Model name of the car", example = "CLIO 3", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "Model is required")
	private String model;
	
	@Schema(description = "Color of the car. Absent if never set", example = "green")
	private String color;
	
	@Schema(description = " Serial number of the car. Absent if never set", example = "AFIHZFHUAHFAJBDFHVFEJA")
	private String serial;
}
