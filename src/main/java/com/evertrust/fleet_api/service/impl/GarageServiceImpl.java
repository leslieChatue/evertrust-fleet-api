package com.evertrust.fleet_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.evertrust.fleet_api.dto.request.CreateGarageRequest;
import com.evertrust.fleet_api.dto.request.UpdateGarageRequest;
import com.evertrust.fleet_api.dto.response.GarageResponse;
import com.evertrust.fleet_api.exception.CarNotFoundException;
import com.evertrust.fleet_api.exception.GarageAlreadyExistsException;
import com.evertrust.fleet_api.exception.GarageCapacityExceededException;
import com.evertrust.fleet_api.exception.GarageNotFoundException;
import com.evertrust.fleet_api.mapper.GarageMapper;
import com.evertrust.fleet_api.model.Garage;
import com.evertrust.fleet_api.repository.CarRepository;
import com.evertrust.fleet_api.repository.GarageRepository;
import com.evertrust.fleet_api.service.GarageService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the GarageService interface.
 */

@Service
@RequiredArgsConstructor
public class GarageServiceImpl implements GarageService {
	private final GarageRepository garageRepository;

	private final GarageMapper garageMapper;

	private final CarRepository carRepository;

	private Garage findGarageByName(String name) {

		return garageRepository.findByName(name).orElseThrow(() -> new GarageNotFoundException(name));
	}

	@Override
	public GarageResponse createGarage(CreateGarageRequest request) {

		if (garageRepository.existsByName(request.getName())) {

			throw new GarageAlreadyExistsException(request.getName());
		}

		validateCapacity(request.getCars(), request.getOccupationLimit());

		validateCarsExist(request.getCars());

		Garage garage = garageMapper.toEntityRequest(request);

		garageRepository.save(garage);

		return garageMapper.toDTO(garage);
	}

	@Override
	public GarageResponse updateGarageByName(String name, UpdateGarageRequest request) {

		Garage garage = findGarageByName(name);

		validateCapacity(request.getCars(), request.getOccupationLimit());

		validateCarsExist(request.getCars());

		garage.setCars(request.getCars());

		garage.setOccupationLimit(request.getOccupationLimit());

		return garageMapper.toDTO(garageRepository.save(garage));
	}

	/**
	 * Validates that the number of cars in the provided list does not exceed the
	 * specified limit.
	 * If the limit is exceeded, it throws a GarageCapacityExceededException.
	 *
	 * @param cars  the list of car number plates to validate
	 * @param limit the maximum allowed number of cars
	 * @throws GarageCapacityExceededException if the number of cars exceeds the limit
	 * **/
	private void validateCapacity(List<String> cars, int limit) {

		if (cars.size() > limit) {

			throw new GarageCapacityExceededException("Garage capacity exceeded");
		}
	}

	/**
	 * Validates that all cars in the provided list exist in the database.
	 * If any car does not exist, it throws a CarNotFoundException.
	 *
	 * @param cars the list of car number plates to validate
	 * @throws CarNotFoundException if any car does not exist
	 */
	private void validateCarsExist(List<String> cars) {

		for (String numberPlate : cars) {

			if (!carRepository.existsByNumberPlate(numberPlate)) {

				throw new CarNotFoundException(numberPlate);
			}
		}
	}

	@Override
	public List<GarageResponse> getAllGarages() {
		
		return garageMapper.toDTOList(garageRepository.findAll());
	}

	@Override
	public GarageResponse getGarageByName(String name) {
		
		return garageMapper.toDTO(findGarageByName(name));
	}

	@Override
	public void deleteGarageByName(String name) {
	
		Garage garage = findGarageByName(name);

		garageRepository.deleteByName(garage.getName());
		
	}

}
