package com.evertrust.fleet_api.repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.evertrust.fleet_api.model.Car;
/**
 * Repository class for managing Car entities in memory.
 */

@Repository
public class CarRepository {

	private final ConcurrentHashMap<String, Car> cars = new ConcurrentHashMap<>();
	
	// Add a new car to the repository
	/**
	 * Saves a car to the repository.
	 *
	 * @param car the car to be saved
	 * @return the saved car
	 */
	public Car saveCar(Car car) {
		cars.put(car.getNumberPlate(), car);
		return car;
	}
	
	// Get a car by its number plate
	/**
	 * Retrieves a car from the repository by its number plate.
	 *
	 * @param numberplate the number plate of the car to be retrieved
	 * @return the car with the specified number plate, or null if not found
	 */
	public Optional<Car> getCarByNumberPlate(String numberplate) {
		return Optional.ofNullable(cars.get(numberplate));
	}
	
	//Get all cars in the repository
	/**
	 * Retrieves all cars from the repository.
	 *
	 * @return a map of all cars in the repository, where the key is the number plate and the value is the car
	 */
	public List<Car> getAllCars() {
		return  cars.values().stream().toList();
	}
	
	/**
	 * Checks if a car with the specified number plate exists in the repository.
	 */
	  public boolean existsByNumberPlate(String numberPlate) {

	        return cars.containsKey(numberPlate);
	    }

	
	//Delete a car from the repository
	/**
	 * Deletes a car from the repository by its number plate.
	 */
	public void deleteCar(String numberPlate) {
		cars.remove(numberPlate);
		
	}
}
