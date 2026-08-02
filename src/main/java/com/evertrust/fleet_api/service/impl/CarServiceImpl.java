package com.evertrust.fleet_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.evertrust.fleet_api.dto.request.CreateCarRequest;
import com.evertrust.fleet_api.dto.request.UpdateCarRequest;
import com.evertrust.fleet_api.dto.response.CarResponse;
import com.evertrust.fleet_api.exception.CarAlreadyExistsException;
import com.evertrust.fleet_api.exception.CarAlreadyUsedException;
import com.evertrust.fleet_api.exception.CarNotFoundException;
import com.evertrust.fleet_api.mapper.CarMapper;
import com.evertrust.fleet_api.model.Car;
import com.evertrust.fleet_api.repository.CarRepository;
import com.evertrust.fleet_api.repository.GarageRepository;
import com.evertrust.fleet_api.service.CarService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the CarService interface.
 * This class provides methods to manage car-related operations.
 */

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

	private final CarRepository carRepository;
	private final CarMapper carMapper;
	private final GarageRepository garageRepository;
	
	@Override
	public CarResponse createCar(CreateCarRequest carRequest) {
		//1-> Check if the car with the given number plate already exists in the database
		if(carRepository.existsByNumberPlate(
	            carRequest.getNumberPlate())) {
	        throw new CarAlreadyExistsException(
	                carRequest.getNumberPlate()
	        );
	    }
		//2 -> Create Car object from the request data and save it to the database
		Car car = carMapper.toEntityRequest(carRequest);
		
		//3 -> If the car does not exist, create a new car object using the request data
	    carRepository.saveCar(car);

	    //4 -> Convert the car object to a CarResponse DTO and return it
	    return carMapper.toDTO(car);
	}

	/**
	 * Helper method to find a car by its number plate.
	 * If the car is not found, it throws a CarNotFoundException.
	 *
	 * @param numberPlate the number plate of the car to be found
	 * @return the Car object if found
	 * @throws CarNotFoundException if the car is not found
	 */
	private Car findCarByNumberPlate(String numberPlate) {
		return carRepository.getCarByNumberPlate(numberPlate)
				.orElseThrow(() -> new CarNotFoundException("Car not found with this numberplate : " + numberPlate));
	}
	@Override
	public List<CarResponse> getAllCars() {
		return carMapper.toDTOList(carRepository.getAllCars());
	}

	@Override	
	public CarResponse getCarByNumberPlate(String numberPlate) {
	    return carMapper.toDTO(findCarByNumberPlate(numberPlate));
	}

	@Override
	public CarResponse updateCarByNumberPlate(String numberPlate, UpdateCarRequest carRequest) {
		Car car = findCarByNumberPlate(numberPlate);
		if(car!= null) {
			car.setModel(carRequest.getModel());
			car.setColor(carRequest.getColor());
			car.setSerial(carRequest.getSerial());
			carRepository.saveCar(car);
			return carMapper.toDTO(car);
		}
		return null;
	}

	@Override
	public void deleteCarByNumberPlate(String numberPlate) {
		// 1-> Check if the car exists before attempting to delete it
		Car car = findCarByNumberPlate(numberPlate);
		//2-> I check if the car is associated with any garage before deleting it
		if (garageRepository.findAll().stream()
				.anyMatch(garage -> garage.getCars().contains(car.getNumberPlate()))) {
			throw new CarAlreadyUsedException(numberPlate);
		}else {
			//3-> If the car is not associated with any garage, proceed to delete it
			carRepository.deleteCar(numberPlate);
		}
		
	}

}
