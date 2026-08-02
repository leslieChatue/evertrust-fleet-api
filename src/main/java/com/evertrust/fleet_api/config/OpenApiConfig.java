package com.evertrust.fleet_api.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Configuration class for OpenAPI documentation.
 * This class sets up the OpenAPI specification for the Fleet API,
 * including API information, version, description, and security schemes.
 */

@Configuration
public class OpenApiConfig {


    @Bean
     public OpenAPI fleetApiOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("Fleet API")
                        .version("1.0.0")
                        .description("""
                                Backend REST API managing cars, garages and authentication tokens.

                                This API provides:
                                - Token lifecycle management
                                - Car registration and management
                                - Garage management

                                All protected endpoints require a valid token
                                provided through the token-authentication header.
                                """)
                        .contact(new Contact()
                                .name("Evertrust Technical Test")
                        )
                )

                .servers(List.of(
                	    new Server()
                	        .url("http://localhost:9000")
                	        .description("Local development server")
                	))
                .components(new Components()

                        .addSecuritySchemes(
                                "TokenAuthentication",
                                new SecurityScheme()

                                        .name("token-authentication")

                                        .type(SecurityScheme.Type.APIKEY)

                                        .in(SecurityScheme.In.HEADER)

                                        .description(
                                                "Authentication token obtained from POST /tokens"
                                        )
                        )
                );
    }
}