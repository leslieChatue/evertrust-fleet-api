# Fleet API

Backend REST technical test for Evertrust


## Description

REST API managing:

- Authentication tokens
- Cars
- Garages


## Technical stack

Java 21

Spring Boot 3.5

Maven

MapStruct

Lombok

JUnit 5

Mockito


## Architecture

config

filter

controller

service

repository

model

mapper

dto

exception



## Running the application


mvn clean install

mvn spring-boot:run



Application available:

http://localhost:9000


Swagger:

http://localhost:9000/swagger-ui/index.html



## Authentication


1. Create token

POST /tokens


2. Use header

token-authentication: xxx



## API endpoints


### Token

POST /tokens

GET /tokens/{token}

DELETE /tokens/{token}



### Cars

POST /cars

GET /cars

GET /cars/{numberplate}

PUT /cars/{numberplate}

DELETE /cars/{numberplate}



### Garages

POST /garages

GET /garages

GET /garages/{name}

PUT /garages/{name}

DELETE /garages/{name}



## Error handling


The API follows RFC 7807 Problem Details.


Example:


{
"type":"",
"title":"",
"status":404,
"detail":"Car not found"
"instance" "http://localhost:9000/tokens/xxx"
}



## Tests


Run tests:

mvn test



## Design decisions


### Persistence

In-memory persistence using ConcurrentHashMap.

Database was intentionally not implemented because the specification does not require it.



### Authentication

Token based authentication through custom Spring Filter.


### Mapping

MapStruct is used to isolate API DTOs from domain models.


## Possible improvements


- Add PostgreSQL persistence
- Add Docker deployment
- Add CI/CD pipeline