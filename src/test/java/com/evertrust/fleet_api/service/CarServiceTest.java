package com.evertrust.fleet_api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.evertrust.fleet_api.dto.request.CreateCarRequest;
import com.evertrust.fleet_api.dto.request.UpdateCarRequest;
import com.evertrust.fleet_api.dto.response.CarResponse;
import com.evertrust.fleet_api.exception.CarAlreadyExistsException;
import com.evertrust.fleet_api.exception.CarAlreadyUsedException;
import com.evertrust.fleet_api.exception.CarNotFoundException;
import com.evertrust.fleet_api.mapper.CarMapper;
import com.evertrust.fleet_api.model.Car;
import com.evertrust.fleet_api.model.Garage;
import com.evertrust.fleet_api.repository.CarRepository;
import com.evertrust.fleet_api.repository.GarageRepository;
import com.evertrust.fleet_api.service.impl.CarServiceImpl;

@ExtendWith(MockitoExtension.class)
public class CarServiceTest {

	@Mock
	private CarRepository carRepository;

	@Mock
	private GarageRepository garageRepository;

	@Mock
	private CarMapper carMapper;

	@InjectMocks
	private CarServiceImpl carService;

	@Test
	@DisplayName("Test createCar method - Success")
	public void testCreateCarSucces() {
		Car car = Car.builder().numberPlate("ABC123").color("blue").model("TOYOTA").serial("AZEAEAZAEAAEDZ3").build();
		when(carRepository.existsByNumberPlate("ABC123")).thenReturn(false);
		CarResponse carResponse = CarResponse.builder().numberPlate("ABC123").color("blue").model("TOYOTA")
				.serial("AZEAEAZAEAAEDZ3").build();
		when(carMapper.toDTO(car)).thenReturn(carResponse);
		CreateCarRequest carRequest = CreateCarRequest.builder().numberPlate("ABC123").color("blue").model("TOYOTA")
				.serial("AZEAEAZAEAAEDZ3").build();
		when(carMapper.toEntityRequest(carRequest)).thenReturn(car);
		CarResponse result = carService.createCar(carRequest);
		assertEquals(carResponse, result);
		verify(carRepository).existsByNumberPlate("ABC123");
		verify(carRepository).saveCar(car);
		verify(carMapper).toDTO(car);

	}

	@Test
	@DisplayName("Test createCar method - Failure: Car already exists")
	public void testCreateCarFailed_shouldThrowExceptionWhenCarAlreadyExists() {
		Car car = Car.builder().numberPlate("ABC123").model("TOYOTA").color("RED").serial("123456789").build();
		when(carRepository.existsByNumberPlate(car.getNumberPlate())).thenReturn(true);
		CreateCarRequest carRequest = CreateCarRequest.builder().numberPlate("ABC123").model("TOYOTA").color("RED")
				.serial("123456789").build();
		assertThrows(CarAlreadyExistsException.class, () -> {
			carService.createCar(carRequest);
		});
		verify(carRepository).existsByNumberPlate("ABC123");
	}

	@Test
	@DisplayName("Test updateCar method - Success")
	public void testUpdateCar() {
		Car car = Car.builder().numberPlate("ABC123").color("blue").model("TOYOTA").serial("AZEAEAZAEAAEDZ3").build();
		when(carRepository.getCarByNumberPlate("ABC123")).thenReturn(Optional.of(car));
		UpdateCarRequest carRequest = UpdateCarRequest.builder().color("blue").model("TOYOTA").serial("AZEAEAZAEAAEDZ3")
				.build();
		CarResponse carResponse = CarResponse.builder().numberPlate("ABC123").color("blue").model("TOYOTA")
				.serial("AZEAEAZAEAAEDZ3").build();
		when(carMapper.toDTO(car)).thenReturn(carResponse);
		CarResponse result = carService.updateCarByNumberPlate("ABC123", carRequest);
		assertEquals(carResponse, result);
		verify(carRepository).getCarByNumberPlate("ABC123");
		verify(carRepository).saveCar(car);
		verify(carMapper).toDTO(car);
	}

	@Test
	@DisplayName("Test updateCar method - Failure: Car is unknown")
	public void testUpdateCarFailed_shouldThrowExceptionWhenCarIsUnknown() {
		when(carRepository.getCarByNumberPlate("car-not-exists")).thenReturn(Optional.empty());
		UpdateCarRequest carRequest = new UpdateCarRequest("TOYOTA", "Blue", "AZEAZAEZZEAZZE");
		assertThrows(CarNotFoundException.class, () -> {
			carService.updateCarByNumberPlate("car-not-exists", carRequest);
		});
	}

	@Test
	@DisplayName("Test deleteCar method - Success")
	public void testDeleteCarSucces() {
		Car car = Car.builder().numberPlate("ABC123").model("TOYOTA").build();
		when(carRepository.getCarByNumberPlate("ABC123")).thenReturn(Optional.of(car));
		when(garageRepository.findAll()).thenReturn(List.of());
		carService.deleteCarByNumberPlate("ABC123");
		verify(carRepository).deleteCar("ABC123");
	}

	@Test
	@DisplayName("Test deleteCar method - Failure: Car is used in garage")
	public void testDeleteCarFailed_shouldThrowExceptionWhenCarIsUsedInGarage() {
		List<String> cars = List.of("ABC123", "DEF456", "GHI789");
		Garage garage = Garage.builder().name("Garage 1").occupationLimit(2).cars(cars).build();
		when(garageRepository.findAll()).thenReturn(List.of(garage));
		Car carWillDelete = Car.builder().numberPlate("ABC123").model("TOYOTA").color("RED").serial("123456789")
				.build();
		when(carRepository.getCarByNumberPlate("ABC123")).thenReturn(Optional.of(carWillDelete));
		assertThrows(CarAlreadyUsedException.class, () -> {
			carService.deleteCarByNumberPlate("ABC123");
		});
		verify(garageRepository).findAll();
		verify(carRepository).getCarByNumberPlate("ABC123"); //
	}

	@Test
	@DisplayName("Test getCarByNumberPlate method - Success")
	public void testGetCarByNumberPlate() {
		Car car = Car.builder().numberPlate("ABC123").model("TOYATA").color("RED").serial("123456789").build();
		CarResponse carResponse = CarResponse.builder().numberPlate("ABC123").model("TOYOTA").color("RED")
				.serial("123456789").build();
		when(carRepository.getCarByNumberPlate("ABC123")).thenReturn(Optional.of(car));
		when(carMapper.toDTO(car)).thenReturn(carResponse);
		CarResponse result = carService.getCarByNumberPlate("ABC123");
		assertEquals(carResponse, result);
		verify(carRepository).getCarByNumberPlate("ABC123");
	}

	@Test
	@DisplayName("Test getCarByNumberPlate method - Failure: Car is unknown")
	public void testGetCarByNumberPlateFailed_shouldThrowExceptionWhenCarIsUnknown() {

		when(carRepository.getCarByNumberPlate("ABC123")).thenReturn(Optional.empty());
		assertThrows(CarNotFoundException.class, () -> {
			carService.getCarByNumberPlate("ABC123");
		});
	}

	@Test
	@DisplayName("Test getAllCars method - Success")
	public void testGetAllCars() {
		// 1-> I get all cars from the repository
		List<Car> cars = List.of(
				Car.builder().numberPlate("ABC123").model("TOYOTA").color("RED").serial("123456789").build(),
				Car.builder().numberPlate("DEF456").model("HONDA").color("BLUE").serial("987654321").build());
		when(carRepository.getAllCars()).thenReturn(cars);
		// 2-> I convert the list of cars to a list of CarResponse DTOs
		List<CarResponse> carResponses = List.of(
				CarResponse.builder().numberPlate("ABC123").model("TOYOTA").color("RED").serial("123456789").build(),
				CarResponse.builder().numberPlate("DEF456").model("HONDA").color("BLUE").serial("987654321").build());
		// 3-> I return the list of CarResponse DTOs
		when(carMapper.toDTOList(cars)).thenReturn(carResponses);
		List<CarResponse> result = carService.getAllCars();

		// 4-> I verify that the result is not null and has the expected size
		assertEquals(carResponses.size(), result.size());
		verify(carRepository, times(1)).getAllCars();
	}

}
