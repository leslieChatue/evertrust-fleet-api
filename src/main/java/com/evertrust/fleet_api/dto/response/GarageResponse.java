package com.evertrust.fleet_api.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * GarageResponse is a Data Transfer Object (DTO) that represents the response
 * structure for a garage. It contains essential information about the garage,
 * including its unique name, a list of registered car number plates, and the
 * maximum number of cars allowed in the garage. This class is used to transfer
 * garage data between the server and clients in a structured format.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "GarageResponse", description = "Representation of a garage containing registered cars")
public class GarageResponse {

	@JsonProperty("name")
	@Schema(description = "Unique garage name", example = "Garage la place", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@JsonProperty("cars")
	@Schema(description = "List of car numberplates stored in the garage", example = "[\"AQ-335-JX\"]", requiredMode = Schema.RequiredMode.REQUIRED)
	private List<String> cars;

	@JsonProperty("occupationLimit")
	@Schema(description = "Maximum number of cars allowed", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer occupationLimit;

}