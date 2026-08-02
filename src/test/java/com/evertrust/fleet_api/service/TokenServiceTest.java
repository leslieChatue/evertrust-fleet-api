package com.evertrust.fleet_api.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.evertrust.fleet_api.dto.response.TokenResponse;
import com.evertrust.fleet_api.exception.InvalidTokenException;
import com.evertrust.fleet_api.exception.TokenNotFoundException;
import com.evertrust.fleet_api.mapper.TokenMapper;
import com.evertrust.fleet_api.model.Token;
import com.evertrust.fleet_api.repository.TokenRepository;
import com.evertrust.fleet_api.service.impl.TokenServiceImpl;

@ExtendWith(MockitoExtension.class)
class TokenServiceTest {
	@Mock
	private TokenRepository tokenRepository;

	@Mock
	private TokenMapper tokenMapper;

	@InjectMocks
	private TokenServiceImpl tokenService;

	@Test
	@DisplayName("Should create token successfully")
	void shouldCreateTokenSuccessfullyTest() {

		Token token = Token.builder().token("abc").expiration(Instant.now().plusSeconds(3600)).build();

		TokenResponse response = new TokenResponse("abc", token.getExpiration());

		when(tokenMapper.toDTO(any(Token.class))).thenReturn(response);

		TokenResponse result = tokenService.createToken();

		assertThat(result.getToken()).isEqualTo("abc");

		verify(tokenRepository).save(any(Token.class));
	}
	@Test
	@DisplayName("Should throw InvalidTokenException when token creation fails")
	void testCheckTokenWithWrongExpiration_ThenReturnInvalidTokenException() {
		// Simulate an expired token retrieved from repository
		Token token = Token.builder().token("abc").expiration(Instant.now().minusSeconds(3600)).build();//15h05
		when(tokenRepository.findByToken("abc")).thenReturn(java.util.Optional.of(token));
		assertThrows(InvalidTokenException.class, () -> {
			tokenService.checkToken(token.getToken());
		});
		verify(tokenRepository).findByToken("abc");
	}
	@Test
	@DisplayName("Should handle token without found token")
	void testTokenWithoutFoundToken_ThenReturnNotFoundException() {
		// Simulate a scenario where the token is not found
		when(tokenRepository.findByToken("non-existent-token")).thenReturn(java.util.Optional.empty());
		assertThrows(TokenNotFoundException.class, () -> {
			tokenService.checkToken("non-existent-token");
		});
		verify(tokenRepository).findByToken("non-existent-token");
	}
}
