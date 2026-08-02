package com.evertrust.fleet_api.exception;

/**
 * Exception thrown when the garage capacity is exceeded.
 * The number of cars in a garage cannot exceed occupationLimit.
 */
public class GarageCapacityExceededException extends FleetApiException {
	  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	  public GarageCapacityExceededException(
	            String garageName
	    ) {

	        super(
	          "Garage capacity exceeded : "
	          + garageName
	        );
	    }
}
