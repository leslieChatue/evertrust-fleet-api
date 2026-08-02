package com.evertrust.fleet_api.service;

/**
 * Interface contrat of entity Token
 */


import com.evertrust.fleet_api.dto.response.TokenResponse;

public interface TokenService {

	TokenResponse createToken();
	
	TokenResponse getToken(String token);
	
	TokenResponse checkToken(String token);
	
	void deleteTokenBy(String token);
	
	void validateToken(String token);
}

