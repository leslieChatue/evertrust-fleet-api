package com.evertrust.fleet_api.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.evertrust.fleet_api.filter.TokenAuthenticationFilter;

import lombok.RequiredArgsConstructor;

/**
 * Configuration filter class
 */

@Configuration
@RequiredArgsConstructor
public class FilterConfig {

	private final TokenAuthenticationFilter tokenAuthenticationFilter;

	@Bean
	public FilterRegistrationBean<TokenAuthenticationFilter> tokenFilter() {

		FilterRegistrationBean<TokenAuthenticationFilter> registration = new FilterRegistrationBean<>();

		registration.setFilter(tokenAuthenticationFilter);

		registration.addUrlPatterns("/cars", "/cars/*", "/garages", "/garages/*");

		registration.setOrder(1);

		return registration;
	}

}