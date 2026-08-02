package com.evertrust.fleet_api.exception;

public class GarageAlreadyExistsException extends FleetApiException {
	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	 public GarageAlreadyExistsException(String name) {

	        super(
	            "Garage already exists with name : " + name
	        );
	    }
}
