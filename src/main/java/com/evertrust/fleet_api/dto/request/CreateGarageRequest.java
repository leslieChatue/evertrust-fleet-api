package com.evertrust.fleet_api.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request payload used to create a new garage.
 * This class contains the necessary information to register a new garage, including its name,
 * the list of registered car numberplates, and the maximum occupation limit.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "CreateGarageRequest", description = "Request payload used to create a garage")
public class CreateGarageRequest {

	@NotBlank(message = "Garage name is required")
	@Schema(description = "Unique garage name", example = "Garage la place", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@NotNull(message = "Cars list is required")
	@Schema(description = "List of registered car numberplates", example = "[\"AQ-335-JX\"]", requiredMode = Schema.RequiredMode.REQUIRED)
	private List<String> cars;

	@NotNull(message = "Occupation limit is required")
	@Schema(description = "Maximum number of cars allowed", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer occupationLimit;
}
