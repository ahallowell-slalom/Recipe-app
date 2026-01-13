# Fridge Inventory and Recipe Suggestion App

A Spring Boot web application for managing fridge inventory and getting AI-powered recipe suggestions from Recipes.com.

## Features
- User registration and authentication
- Fridge inventory management
- Recipe suggestions based on available ingredients

## Prerequisites
- Java 17
- Maven

## Running the Application
1. Clone the repository
2. Navigate to the project directory
3. Run `mvn spring-boot:run`

The application will start on http://localhost:8080

## API Endpoints
- GET /register - Registration form
- POST /register - Register user
- GET /login - Login form
- POST /login - Login
- GET /home - Home page (authenticated)

## Database
Uses H2 in-memory database for development.