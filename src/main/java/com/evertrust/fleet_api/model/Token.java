package com.evertrust.fleet_api.model;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Manages the lifecycle of authentication tokens.
      All Car and Garage endpoints require a valid token provided in the `token-authentication`
      header. A token that has been deleted is no longer valid.

 * */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Token {

	private String token;
	private Instant expiration;
}
