package com.evertrust.fleet_api.exception;

/**
 * Exception thrown when a token is not found in the system.
 * Token not exist
 */
public class TokenNotFoundException extends FleetApiException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TokenNotFoundException() {

		super(
			"Token not found : "
		);
	}

}
