package com.evertrust.fleet_api.contoller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class CarControllerTest {

	@Autowired
	private MockMvc mockMvc;

	private String createToken() throws Exception {

		String response = mockMvc.perform(post("/tokens"))

				.andReturn().getResponse().getContentAsString();

		return JsonPath.read(response, "$.token");

	}

	@Test
	@DisplayName("Should reject car creation without token")
	void shouldRejectCreationWithoutToken() throws Exception {

		mockMvc.perform(post("/cars")

				.contentType(MediaType.APPLICATION_JSON)

				.content("""
						{
						  "numberPlate":"AA-123-BB",
						  "model":"CLIO"
						}
						"""))

				.andExpect(status().isUnauthorized());

	}

	@Test
	@DisplayName("Should create car with valid token")
	void shouldCreateCarWithToken() throws Exception {

		String token = createToken();

		mockMvc.perform(post("/cars")

				.header("token-authentication", token)

				.contentType(MediaType.APPLICATION_JSON)

				.content("""
						{
						  "numberPlate":"AA-123-BB",
						  "model":"CLIO",
						  "color":"RED",
						  "serial":"123456"
						}
						"""))

				.andExpect(status().isCreated())

				.andExpect(jsonPath("$.numberPlate").value("AA-123-BB"));

	}

	@Test
	@DisplayName("Should get all cars")
	void shouldGetCars() throws Exception {

		String token = createToken();

		mockMvc.perform(get("/cars")

				.header("token-authentication", token))

				.andExpect(status().isOk());

	}

}