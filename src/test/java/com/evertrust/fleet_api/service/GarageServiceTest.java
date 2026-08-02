package com.evertrust.fleet_api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

import com.evertrust.fleet_api.dto.request.CreateGarageRequest;
import com.evertrust.fleet_api.dto.request.UpdateGarageRequest;
import com.evertrust.fleet_api.dto.response.GarageResponse;
import com.evertrust.fleet_api.exception.GarageAlreadyExistsException;
import com.evertrust.fleet_api.exception.GarageCapacityExceededException;
import com.evertrust.fleet_api.exception.GarageNotFoundException;
import com.evertrust.fleet_api.mapper.GarageMapper;
import com.evertrust.fleet_api.model.Car;
import com.evertrust.fleet_api.model.Garage;
import com.evertrust.fleet_api.repository.CarRepository;
import com.evertrust.fleet_api.repository.GarageRepository;
import com.evertrust.fleet_api.service.impl.GarageServiceImpl;

@ExtendWith(MockitoExtension.class)
class GarageServiceTest {

	@Mock
	private GarageRepository garageRepository;

	@Mock
	private GarageMapper garageMapper;
	

	@Mock
	private CarRepository carRepository;


	@InjectMocks
	private GarageServiceImpl garageService;

	@Test
	@DisplayName("Should create garage successfully")
	void testCreateGarageSuccess_shouldCreateGarageSuccessfully() {
		CreateGarageRequest request = CreateGarageRequest.builder().name("Garage Paris").cars(List.of())
				.occupationLimit(10).build();
		Garage garage = Garage.builder().name("Garage Paris").cars(List.of()).occupationLimit(10).build();
		GarageResponse response = GarageResponse.builder().name("Garage Paris").cars(List.of()).occupationLimit(10)
				.build();
		when(garageRepository.existsByName("Garage Paris")).thenReturn(false);
		when(garageMapper.toEntityRequest(request)).thenReturn(garage);
		when(garageRepository.save(garage)).thenReturn(garage);
		when(garageMapper.toDTO(garage)).thenReturn(response);
		GarageResponse result = garageService.createGarage(request);
		assertEquals(response, result);
		verify(garageRepository).existsByName("Garage Paris");
		verify(garageRepository).save(garage);
		verify(garageMapper).toDTO(garage);
	}

	@Test
	@DisplayName("Should throw exception when garage already exists")
	void testCreateGarageFailed_shouldThrowExceptionWhenGarageAlreadyExists() {
		
		CreateGarageRequest request = CreateGarageRequest.builder().name("Garage Paris").cars(List.of())
				.occupationLimit(10).build();
		Garage garage = Garage.builder().name("Garage Paris").build();
		when(garageRepository.existsByName("Garage Paris")).thenReturn(true);
		assertThrows(GarageAlreadyExistsException.class, () -> garageService.createGarage(request));
		verify(garageRepository).existsByName(garage.getName());
	}

	@Test
	@DisplayName("Should throw exception when garage capacity is exceeded")
	void testCapacityGarageFailded_shouldThrowExceptionWhenGarageCapacityExceeded() {
		CreateGarageRequest request = CreateGarageRequest.builder().name("Garage Paris")
				.cars(List.of("ABC123", "DEF456")).occupationLimit(1).build();
		assertThrows(GarageCapacityExceededException.class, () -> garageService.createGarage(request));

	}

	@Test
	@DisplayName("Should return garage by name")
	void testGetGarageByNameSuccess_shouldReturnGarageByName() {
		Garage garage = Garage.builder().name("Garage Paris").cars(List.of("ABC123")).occupationLimit(5).build();
		GarageResponse response = GarageResponse.builder().name("Garage Paris").cars(List.of("ABC123"))
				.occupationLimit(5).build();
		when(garageRepository.findByName("Garage Paris")).thenReturn(Optional.of(garage));
		when(garageMapper.toDTO(garage)).thenReturn(response);
		GarageResponse result = garageService.getGarageByName("Garage Paris");
		assertEquals(response, result);
		verify(garageRepository).findByName("Garage Paris");
		verify(garageMapper).toDTO(garage);
	}

	@Test
	@DisplayName("Should throw exception when garage does not exist")
	void testGetGarageByNameFailded_shouldThrowExceptionWhenGarageDoesNotExist() {
		when(garageRepository.findByName("Unknown")).thenReturn(Optional.empty());
		assertThrows(GarageNotFoundException.class, () -> garageService.getGarageByName("Unknown"));
	}

	@Test
	@DisplayName("Should return all garages")
	void getAllGarageTest_shouldReturnAllGarages() {
		List<Garage> garages = List
				.of(Garage.builder().name("Garage Paris").occupationLimit(5).cars(List.of()).build());
		List<GarageResponse> responses = List
				.of(GarageResponse.builder().name("Garage Paris").occupationLimit(5).cars(List.of()).build());
		when(garageRepository.findAll()).thenReturn(garages);
		when(garageMapper.toDTOList(garages)).thenReturn(responses);
		List<GarageResponse> result = garageService.getAllGarages();
		assertEquals(1, result.size());
		verify(garageRepository).findAll();
	}

	@Test
	@DisplayName("Should update garage successfully")
	void updateGarageTestSuccess_shouldUpdateGarageSuccessfully() {
		Garage garage = Garage.builder().name("Garage Paris").cars(List.of("ABC123","DEF456")).occupationLimit(5).build();
		Car car = Car.builder().numberPlate(garage.getCars().getFirst()).color("blue").serial("AZERTYUOPL").build();
		when(carRepository.existsByNumberPlate(car.getNumberPlate())).thenReturn(true);
		UpdateGarageRequest request = UpdateGarageRequest.builder().cars(List.of("ABC123")).occupationLimit(10).build();
		GarageResponse response = GarageResponse.builder().name("Garage Paris").cars(List.of("ABC123"))
				.occupationLimit(10).build();
		when(garageRepository.findByName("Garage Paris")).thenReturn(Optional.of(garage));
	    when(garageRepository.save(garage)).thenReturn(garage);
		when(garageMapper.toDTO(garage)).thenReturn(response);
		GarageResponse result = garageService.updateGarageByName("Garage Paris", request);
		assertEquals(response, result);
		verify(garageRepository).findByName("Garage Paris");
		verify(garageRepository).save(garage);
	}

	@Test
	@DisplayName("Should delete garage successfully")
	void deleteGarageTestSuccessed_shouldDeleteGarageSuccessfully() {
		Garage garage = Garage.builder().name("Garage Paris").cars(List.of()).occupationLimit(5).build();
		when(garageRepository.findByName("Garage Paris")).thenReturn(Optional.of(garage));
		garageService.deleteGarageByName("Garage Paris");
		verify(garageRepository).findByName("Garage Paris");
		verify(garageRepository).deleteByName("Garage Paris");
	}

	@Test
	@DisplayName("Should throw exception when deleting unknown garage")
	void deleteGarageTestFailded_shouldThrowExceptionWhenDeletingUnknownGarage() {
		when(garageRepository.findByName("Unknown")).thenReturn(Optional.empty());
		assertThrows(GarageNotFoundException.class, () -> garageService.deleteGarageByName("Unknown"));
		verify(garageRepository).findByName("Unknown");

	}

}