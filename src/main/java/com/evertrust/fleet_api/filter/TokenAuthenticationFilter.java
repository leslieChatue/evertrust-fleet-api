package com.evertrust.fleet_api.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.evertrust.fleet_api.exception.InvalidTokenException;
import com.evertrust.fleet_api.service.TokenService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
/**
 * Authentication Filtrer for private endpoints
 */

@Component
@RequiredArgsConstructor
public class TokenAuthenticationFilter extends OncePerRequestFilter {

	private final TokenService tokenService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String path = request.getRequestURI();

		/*
		 * Public endpoints: Token creation and token management
		 */
		if (path.startsWith("/tokens")) {
			filterChain.doFilter(request, response);
			return;
		}

		String token = request.getHeader("token-authentication");

		try {
			if (token == null || token.isBlank()) {

				throw new InvalidTokenException();
			}
			tokenService.validateToken(token);
			filterChain.doFilter(request, response);

		} catch (InvalidTokenException exception) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.setContentType("application/problem+json");
			response.getWriter().write("""
					{
					  "title":"Token is invalid",
					  "status":401,
					  "detail":"A valid token is required"
					}
					""");
		}
	}

}
