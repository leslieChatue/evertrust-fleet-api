package com.evertrust.fleet_api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.evertrust.fleet_api.dto.request.CreateGarageRequest;
import com.evertrust.fleet_api.dto.response.GarageResponse;
import com.evertrust.fleet_api.model.Garage;
/**
 * Mapper interface for converting between Garage entities and GarageResponse DTOs.
 */

@Mapper(componentModel = "spring")
public interface GarageMapper {
	GarageResponse toDTO(Garage garage);
	Garage toEntity(GarageResponse garageResponse);
	Garage toEntityRequest(CreateGarageRequest createGarageRequest);
	List<GarageResponse> toDTOList(List<Garage> listGarage);
}
