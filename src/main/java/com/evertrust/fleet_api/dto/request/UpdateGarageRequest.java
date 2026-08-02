package com.evertrust.fleet_api.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * Request payload used to update an existing garage.
 * This class contains the fields that can be updated for a garage, including the list of registered car numberplates
 * and the maximum occupation limit. The garage name is not included in this request as it is considered immutable once the garage is registered.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "UpdateGarageRequest", description = "Request payload used to update a garage")
public class UpdateGarageRequest {

	@NotNull(message = "Cars list is required")
	@Schema(description = "Updated list of car numberplates", example = "[\"AQ-335-JX\"]", requiredMode = Schema.RequiredMode.REQUIRED)
	private List<String> cars;

	@NotNull(message = "Occupation limit is required")
	@Schema(description = "Maximum capacity", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer occupationLimit;
}
