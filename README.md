# ShowVerse

A Spring Boot application for managing shows and entertainment content.

## Prerequisites

- Java 17 or higher
- Maven (optional - project includes Maven wrapper)

## Running the Application

### Using Maven Wrapper (Recommended)
The project includes Maven wrapper files for consistent builds:

```bash
# On Windows
./mvnw.cmd spring-boot:run

# On Unix/Linux/Mac
./mvnw spring-boot:run
```

### Using System Maven (if installed)
```bash
mvn spring-boot:run
```

## Maven Wrapper Files

- `mvnw` / `mvnw.cmd` - Scripts to run Maven without installation
- `.mvn/wrapper/` - Wrapper configuration (specifies Maven 3.9.14)
- **Purpose**: Ensures consistent builds across all environments

## Accessing H2 Console

Once running, access the H2 database console at:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`