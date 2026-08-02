package com.evertrust.fleet_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  Manages cars. Each car is uniquely identified by its `numberplate`.
      A valid token must be provided in the `token-authentication` header for all car endpoints.
 * */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder 
public class Car {

	private String numberPlate;

	private String model;

	private String color;

	private String serial;
}
