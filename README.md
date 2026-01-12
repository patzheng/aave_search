# Aave Search Project

Spring Boot application for Aave Search.

## Project Structure

```
aave_search/
├── src/
│   ├── main/
│   │   ├── java/com/aavesearch/
│   │   └── resources/
│   └── test/
└── pom.xml
```

## Requirements

- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

## Running the Application

```bash
mvn spring-boot:run
```

Or build and run:

```bash
mvn clean package
java -jar target/aave-search-1.0.0.jar
```

## Testing

```bash
mvn test
```

## API Endpoints

- `GET /api/hello` - Hello endpoint

## Database Setup

1. Create MySQL database and table:

```bash
mysql -u root -p < src/main/resources/schema.sql
```

Or manually create:

```sql
CREATE DATABASE aave_search;
USE aave_search;

CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

2. Update MySQL credentials in `application.properties` if needed:
   - spring.datasource.username
   - spring.datasource.password

## Configuration

Application configuration is in `src/main/resources/application.properties`.

## Technology Stack

- Spring Boot 3.2.0
- MyBatis 3.0.3
- MySQL Connector