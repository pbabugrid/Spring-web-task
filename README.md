# Forge Platform

This is a multi-module Spring Boot project consisting of two independent services that share a single PostgreSQL database.

## Project Structure

```
forge-platform/
├── pom.xml                          # Parent POM with multi-module configuration
├── README.md                        # This file
├── ai-upskilling-service/           # AI Upskilling Service module
│   ├── pom.xml                      # Module POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/forge/ai_upskilling_service/
│   │   │   │       └── AiUpskillingServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   │       └── java/
│   │           └── com/forge/ai_upskilling_service/
│   │               └── AiUpskillingServiceApplicationTests.java
│   └── mvnw*                        # Maven wrapper
└── workforce-service/               # Workforce Service module
    ├── pom.xml                      # Module POM
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/forge/workforce_service/
    │   │   │       └── WorkforceServiceApplication.java
    │   │   └── resources/
    │   │       └── application.properties
    │   └── test/
    │       └── java/
    │           └── com/forge/workforce_service/
    │               └── WorkforceServiceApplicationTests.java
    └── mvnw*                        # Maven wrapper
```

## Modules

- **ai-upskilling-service**: Handles AI upskilling related functionalities
- **workforce-service**: Manages workforce related operations

## Technology Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- PostgreSQL Database
- Lombok
- Maven

## Database

Both services are configured to share the PostgreSQL database `forgeplatform`. Database credentials are read from environment variables and should not be committed to source control.

## Setup for a New Developer

Follow these steps after receiving or cloning the project.

### 1. Install Prerequisites

- Java 17
- Maven
- PostgreSQL

Each service also includes its own Maven wrapper, so Maven installation is optional if you run commands with `./mvnw` inside a service folder.

### 2. Create the Database

Create a PostgreSQL database named `forgeplatform`.

```sql
CREATE DATABASE forgeplatform;
```

If you use vector columns, enable the pgvector extension inside the database:

```sql
CREATE EXTENSION IF NOT EXISTS vector;
```

### 3. Create Local Environment File

Copy the example file:

```bash
cp .env.example .env
```

Then update `.env` with your local PostgreSQL credentials:

```bash
SERVER_PORT=8081
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/forgeplatform
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your_database_password
```

`.env` is ignored by Git, so every developer should create their own local copy. Do not commit real passwords.

### 4. Load Environment Variables

Before running a service from the terminal, load the env file:

```bash
source .env
```

If you use IntelliJ IDEA or another IDE, add these same variables to the Run Configuration environment variables.

### 5. Run Services

Run each service in a separate terminal.

Workforce Service:

```bash
source .env
cd workforce-service
SERVER_PORT=8081 ./mvnw spring-boot:run
```

AI Upskilling Service:

```bash
source .env
cd ai-upskilling-service
SERVER_PORT=8082 ./mvnw spring-boot:run
```

Default service URLs:

- Workforce Service: `http://localhost:8081`
- Workforce Swagger UI: `http://localhost:8081/swagger-ui.html`
- AI Upskilling Service: `http://localhost:8082`

### Production Configuration

In production, do not use `.env` files committed to the project. Inject configuration through the deployment platform:

- Docker or Docker Compose environment variables
- Kubernetes `ConfigMap` for non-secret values
- Kubernetes `Secret` for passwords
- Cloud secret manager such as AWS Secrets Manager, Azure Key Vault, or Google Secret Manager
- CI/CD deployment variables

Required production environment variables:

```bash
SERVER_PORT=8081
SPRING_DATASOURCE_URL=jdbc:postgresql://db-host:5432/forgeplatform
SPRING_DATASOURCE_USERNAME=forge_user
SPRING_DATASOURCE_PASSWORD=secure_password_from_secret_manager
```

For the second service, set `SERVER_PORT=8082`.

### Running All Services

From the root directory:
```bash
mvn clean install
```

Then run each service as above.

## Configuration

Database and server configurations are in each service:

- `src/main/resources/application.properties`

## Building

To build all modules:
```bash
mvn clean install
```

To build a specific module:
```bash
cd <module-name>
mvn clean install
```</content>
<parameter name="filePath">/Users/awankhade/Desktop/try/forge-platform/README.md
