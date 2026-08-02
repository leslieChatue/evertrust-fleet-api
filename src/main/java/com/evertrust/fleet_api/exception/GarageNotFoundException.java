package com.evertrust.fleet_api.exception;

public class GarageNotFoundException extends FleetApiException {


    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public GarageNotFoundException(String name) {

        super(
            "Garage not found with name : " + name
        );
    }
}