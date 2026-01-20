# Spring Bootcamp

A Spring Boot bootcamp project to explore basic setup and configuration of Spring Boot applications.

## Overview

This is a simple Spring Boot application demonstrating REST API development with Spring MVC. The project serves as a learning foundation for understanding Spring Boot project structure and basic web service implementation.

## Technologies

- **Java**: 21
- **Spring Boot**: 4.0.1
- **Build Tool**: Gradle
- **Dependencies**:
  - Spring Boot Starter Web MVC
  - Spring Boot DevTools (development)
  - JUnit Platform (testing)

## Project Structure

``` text
spring-bootcamp/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/dev/maxandriani/spring_bootcamp/
│   │   │       ├── SpringBootcampApplication.java
│   │   │       └── rest/v1/
│   │   │           └── HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── br/dev/maxandriani/spring_bootcamp/
│               └── SpringBootcampApplicationTests.java
├── build.gradle
└── settings.gradle
```

## Getting Started

### Prerequisites

- Java 21 or higher
- Gradle (or use the included Gradle wrapper)

### Building the Project

```bash
./gradlew build
```

### Running the Application

```bash
./gradlew bootRun
```

The application will start on the default port 8080.

## API Endpoints

### Hello Endpoint

**GET** `/v1/hello`

Returns a personalized greeting message.

**Parameters:**

- `param` (required): The name to greet

**Example Request:**

```bash
curl "http://localhost:8080/v1/hello?param=World"
```

**Example Response:**

``` text
Hello World!
```

## Testing

Run the test suite with:

```bash
./gradlew test
```

## Development

The project includes Spring Boot DevTools for automatic restart during development. Any changes to the source code will trigger an automatic application restart.

## Author

Max Andriani (br.dev.maxandriani)

## License

This is an educational project.
