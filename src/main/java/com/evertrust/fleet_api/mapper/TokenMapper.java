package com.evertrust.fleet_api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.evertrust.fleet_api.dto.response.TokenResponse;
import com.evertrust.fleet_api.model.Token;
/**
 * Mapper interface for converting between Token entities and TokenResponse DTOs.
 */

@Mapper(componentModel = "spring")
public interface TokenMapper {

	TokenResponse toDTO(Token token);
	Token toEntity(TokenResponse tokenResponse);
	List<TokenResponse> toDTOList(List<Token> listToken);
}
