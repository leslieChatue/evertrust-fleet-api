package com.evertrust.fleet_api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.evertrust.fleet_api.dto.request.CreateCarRequest;
import com.evertrust.fleet_api.dto.response.CarResponse;
import com.evertrust.fleet_api.model.Car;
/**
 * Mapper interface for converting between Car entities and TokenResponse DTOs.
 */

@Mapper(componentModel = "spring")
public interface CarMapper {
	CarResponse toDTO(Car car);
	Car toEntity(CarResponse carResponse);
	Car toEntityRequest(CreateCarRequest carRequest);
	List<CarResponse> toDTOList(List<Car> listCar);
}
