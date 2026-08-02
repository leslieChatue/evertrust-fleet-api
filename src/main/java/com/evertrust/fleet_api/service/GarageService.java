package com.evertrust.fleet_api.service;

import java.util.List;

import com.evertrust.fleet_api.dto.request.CreateGarageRequest;
import com.evertrust.fleet_api.dto.request.UpdateGarageRequest;
import com.evertrust.fleet_api.dto.response.GarageResponse;
/**
 * Interface contrat of entity Garage
 */

public interface GarageService {
	
	GarageResponse createGarage(CreateGarageRequest garageRequest);
	
	List<GarageResponse> getAllGarages();
	
	GarageResponse getGarageByName(String name);
	
	GarageResponse updateGarageByName(String numberPlate , UpdateGarageRequest garageRequest);
	
	void deleteGarageByName(String name);
}
