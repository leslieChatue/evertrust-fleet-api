package com.evertrust.fleet_api.repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.evertrust.fleet_api.model.Garage;

/**
 * Repository class for managing Garage entities in memory.
 */

@Repository
public class GarageRepository {
	private final ConcurrentHashMap<String, Garage> garages = new ConcurrentHashMap<>();

	public Garage save(Garage garage) {

		garages.put(garage.getName(), garage);

		return garage;
	}

	public Optional<Garage> findByName(String name) {

		return Optional.ofNullable(garages.get(name));
	}

	public List<Garage> findAll() {

		return garages.values().stream().toList();
	}

	public boolean existsByName(String name) {

		return garages.containsKey(name);
	}

	public void deleteByName(String name) {

		garages.remove(name);
	}
}
