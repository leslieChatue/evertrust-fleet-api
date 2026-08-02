package com.evertrust.fleet_api.contoller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
class GarageControllerTest {

	@Autowired
	private MockMvc mockMvc;

	private String createToken() throws Exception {

		String response = mockMvc.perform(post("/tokens"))

				.andReturn().getResponse().getContentAsString();

		return JsonPath.read(response, "$.token");

	}

	@Test
	@DisplayName("Should create garage with valid token")
	void shouldCreateGarage() throws Exception {

		String token = createToken();

		mockMvc.perform(

				post("/garages")

						.header("token-authentication", token)

						.contentType(MediaType.APPLICATION_JSON)

						.content("""
								{
								  "name":"Garage Paris",
								  "cars":[],
								  "occupationLimit":10
								}
								""")

		)

				.andExpect(status().isCreated());

	}

	@Test
	@DisplayName("Should reject garage creation without token")
	void shouldRejectGarageWithoutToken() throws Exception {

		mockMvc.perform(

				post("/garages")

						.contentType(MediaType.APPLICATION_JSON)

						.content("""
								{
								  "name":"Garage Paris",
								  "cars":[],
								  "occupationLimit":10
								}
								""")

		)

				.andExpect(status().isUnauthorized());

	}

}