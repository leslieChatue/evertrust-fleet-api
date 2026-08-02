package com.evertrust.fleet_api.exception;

public abstract class FleetApiException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public FleetApiException(String message) {
        super(message);
    }

}