package com.evertrust.fleet_api.repository;


import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.evertrust.fleet_api.model.Token;
/**
 * Repository class for managing Token entities in memory.
 */

@Repository
public class TokenRepository {
	private final ConcurrentHashMap<String, Token> tokens = new ConcurrentHashMap<>();

	public Token save(Token token) {

		tokens.put(token.getToken(), token);

		return token; 
	}

	public Optional<Token> findByToken(String value) {

		return Optional.ofNullable(tokens.get(value));
	}

	public boolean existsByToken(String value) {

		return tokens.containsKey(value);
	}

	public void deleteByToken(String value) {

		tokens.remove(value);
	}

}
