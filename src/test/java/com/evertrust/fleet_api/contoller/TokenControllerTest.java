package com.evertrust.fleet_api.contoller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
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
class TokenControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	@DisplayName("Should create a token")
	void shouldCreateToken() throws Exception {

		mockMvc.perform(post("/tokens"))

				.andExpect(status().isCreated())

				.andExpect(content().contentType(MediaType.APPLICATION_JSON))

				.andExpect(jsonPath("$.token").exists())

				.andExpect(jsonPath("$.expiration").exists());
	}

	@Test
	@DisplayName("Should check token validity")
	void shouldCheckToken() throws Exception {

		String response = mockMvc.perform(post("/tokens"))

				.andReturn().getResponse().getContentAsString();

		String token = JsonPath.read(response, "$.token");

		mockMvc.perform(get("/tokens/" + token))

				.andExpect(status().isOk())

				.andExpect(jsonPath("$.token").value(token));
	}

	@Test
	@DisplayName("Should delete token")
	void shouldDeleteToken() throws Exception {

		String response = mockMvc.perform(post("/tokens")).andReturn().getResponse().getContentAsString();

		String token = JsonPath.read(response, "$.token");

		mockMvc.perform(delete("/tokens/" + token))

				.andExpect(status().isNoContent());

		mockMvc.perform(get("/tokens/" + token))

				.andExpect(status().isNotFound());
	}

}