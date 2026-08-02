package com.evertrust.fleet_api.exception;

public class InvalidTokenException extends FleetApiException {
	  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	  public InvalidTokenException() {

	        super(
	          "Invalid or expired token"
	        );
	    }
}
