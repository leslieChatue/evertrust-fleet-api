package com.evertrust.fleet_api.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  Manages garages. Each garage is uniquely identified by its `name`.
      The `cars` field references `numberplate` of existing registered cars.
      The number of cars in a garage cannot exceed its `occupationLimit`.
      A car that is referenced by a garage cannot be deleted.
      A valid token must be provided in the `token-authentication` header for all garage endpoints.
 ***/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Garage {

	private String name;
	private List<String> cars;
	private Integer occupationLimit;
}
