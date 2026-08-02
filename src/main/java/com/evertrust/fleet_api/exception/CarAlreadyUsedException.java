package com.evertrust.fleet_api.exception;

/**
 * Exception thrown when a car is already used by a garage and cannot be deleted.
 *	A car that is referenced by a garage cannot be deleted.
 */
public class CarAlreadyUsedException extends FleetApiException {
  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

  public CarAlreadyUsedException(String numberPlate) {

	  super(
	            "Car with number plate "
	            + numberPlate
	            + " is currently used in a garage."
	        );
    }
}
