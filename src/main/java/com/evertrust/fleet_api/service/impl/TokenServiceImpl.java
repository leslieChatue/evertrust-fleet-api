package com.evertrust.fleet_api.service.impl;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.evertrust.fleet_api.dto.response.TokenResponse;
import com.evertrust.fleet_api.exception.InvalidTokenException;
import com.evertrust.fleet_api.exception.TokenNotFoundException;
import com.evertrust.fleet_api.mapper.TokenMapper;
import com.evertrust.fleet_api.model.Token;
import com.evertrust.fleet_api.repository.TokenRepository;
import com.evertrust.fleet_api.service.TokenService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the CarService interface. This class provides methods to
 * manage car-related operations.
 */

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

	private final TokenRepository tokenRepository;
	private final TokenMapper tokenMapper;
	// 1-> I Define a duration for the token (e.g., 1 hour)
		private static final Duration TOKEN_DURATION = Duration.ofHours(1);
	@Override
	public TokenResponse createToken() {

		

		// 2-> I Generate a new token value (I prefer to use UUID)
		String tokenValue = UUID.randomUUID().toString();

		// 3-> I Create a expiration date for the token based on the current time and
		// the defined duration
		Instant expirationDate = Instant.now().plus(TOKEN_DURATION);

		// 4-> I Create a new Token entity and set its properties
		Token token = Token.builder().token(tokenValue).expiration(expirationDate).build();
		
		// 5-> I Save the token entity to the database memory using the tokenRepository
		tokenRepository.save(token);

		// 6-> I Convert the saved token entity to a TokenResponse DTO using the
		// tokenMapper
		return tokenMapper.toDTO(token);

	}

	@Override
	public TokenResponse getToken(String value) {
		return tokenMapper
				.toDTO(tokenRepository.findByToken(value).orElseThrow(TokenNotFoundException::new));
	}

	/**
	 * This method retrieves a token from the repository based on its value.
	 * If the token is not found, it throws a TokenNotFoundException.
	 * 
	 * @param value The value of the token to be retrieved.
	 * @return The Token entity corresponding to the provided value.
	 * @throws TokenNotFoundException if the token is not found in the repository.
	 */
	private Token findToken(String value) {
		return tokenRepository.findByToken(value).orElseThrow(TokenNotFoundException::new);
	}
	
	@Override
	public void deleteTokenBy(String value) {
		// 1-> I Check if the token exists in the repository
		if (!tokenRepository.existsByToken(value)) {
			throw new TokenNotFoundException();
		} else {
			// 2-> I If the token exists, I delete it from the repository
			tokenRepository.deleteByToken(value);
		}
	}
	
	/**
	 * This method validates the expiration of a given token. If the token has expired, it throws an InvalidTokenException.
	 * @param token
	 * @param  description du paramètre
	 * @return description du retour
	 * @throws si erreur
	 */
	 private void validateExpiration(Token token) {
	        if(token.getExpiration()
	                .isBefore(Instant.now())) {

	            throw new InvalidTokenException();
	        }
	    }

	 /**
	  * This method checks if a token exists in the repository and validates its expiration.
	  * If the token does not exist, it throws a TokenNotFoundException.
	  * If the token exists but is expired, it throws an InvalidTokenException.
	  * If the token is valid, it returns a TokenResponse DTO representing the valid token.
	  */
	 @Override
	 public TokenResponse checkToken(String token) {

		    Token existingToken = findToken(token);

		    validateExpiration(existingToken);

		    return tokenMapper.toDTO(existingToken);
		
	 }

	 @Override
	 public void validateToken(String token) {

		 Token existingToken = findToken(token);

		  validateExpiration(existingToken);
		 }

}
