package com.evertrust.fleet_api.exception;

public class CarAlreadyExistsException extends FleetApiException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CarAlreadyExistsException(String numberplate) {

		super("Car already exists with numberplate : " + numberplate);
	}
}
