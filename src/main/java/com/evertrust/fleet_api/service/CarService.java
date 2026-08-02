package com.evertrust.fleet_api.service;

import java.util.List;

import com.evertrust.fleet_api.dto.request.CreateCarRequest;
import com.evertrust.fleet_api.dto.request.UpdateCarRequest;
import com.evertrust.fleet_api.dto.response.CarResponse;
/**
 * Interface contrat of entity car
 */

public interface CarService {

	CarResponse createCar(CreateCarRequest carRequest);
	
	List<CarResponse> getAllCars();
	
	CarResponse getCarByNumberPlate(String numberPlate);
	
	CarResponse updateCarByNumberPlate(String numberPlate , UpdateCarRequest carRequest);
	
	void deleteCarByNumberPlate(String numberPlate);
}
