# Microservices Architecture

A Spring Boot-based microservices project demonstrating service discovery, centralized configuration, API Gateway routing, inter-service communication, and AI-powered order queries.

## Services

- **Customer Service:** Manages customer information using MongoDB.
- **Order Service:** Manages customer orders using MySQL.
- **AI Service:** Answers natural-language questions about order data using Spring AI and Ollama.
- **Config Server:** Provides centralized external configuration.
- **Discovery Server:** Handles service registration and discovery using Eureka.
- **API Gateway:** Provides a single entry point for accessing services.

## Technologies

Java · Spring Boot · Spring Cloud · Spring AI · Eureka · MySQL · MongoDB · Ollama · Maven

## Configuration

Configuration files are maintained in a separate private Git repository and retrieved by the Config Server.
Link: https://github.com/dagi1218/microservices-config.git

## Running the Project

Start the Config Server, Discovery Server, business services, and API Gateway. Ensure the required databases and Ollama model are running before testing the application.

