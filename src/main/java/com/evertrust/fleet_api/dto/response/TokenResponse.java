package com.evertrust.fleet_api.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.Instant;

/**
 * TokenResponse is a Data Transfer Object (DTO) that represents the response
 * structure for an authentication token. It contains essential information
 * about the token, including its unique value and expiration date and time.
 * This class is used to transfer token data between the server and clients in a
 * structured format.
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "TokenResponse", description = "Authentication token returned after successful registration")
public class TokenResponse {

	@JsonProperty("token")
	@Schema(description = "Unique authentication token value", example = "a3f8c2d1-9e4b-4f7a-b6d5-123456789abc", requiredMode = Schema.RequiredMode.REQUIRED)
	private String token;

	@JsonProperty("expiration")
	@Schema(description = "Token expiration date and time in ISO-8601 format", example = "2026-03-26T10:00:00Z", type = "string", format = "date-time", requiredMode = Schema.RequiredMode.REQUIRED)
	private Instant expiration;

}