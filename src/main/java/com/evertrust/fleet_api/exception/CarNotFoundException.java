package com.evertrust.fleet_api.exception;

public class CarNotFoundException extends FleetApiException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CarNotFoundException(String numberplate) {

		super( "Car not found with numberplate : "  + numberplate);
	}
}
