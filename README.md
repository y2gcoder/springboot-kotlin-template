# Spring Boot Kotlin Template

A GitHub template repository for building web applications with Spring Boot and Kotlin.

## Tech Stack

| Category | Details |
|---|---|
| Language | Kotlin 2.2.21, Java 21 |
| Framework | Spring Boot 4.0.3 (Web MVC, Data JPA, Validation, RestClient, Actuator) |
| Database | PostgreSQL 17, Spring Data JPA |
| Testing | Kotest 6.1.3, SpringMockK, Testcontainers, Fixture Monkey |
| Code Style | ktlint |
| CI | GitHub Actions (lint + test) |

## Prerequisites

- Java 21
- Docker (for Testcontainers and Docker Compose)

## Getting Started

### 1. Create a new repository

Click **"Use this template"** on GitHub, or clone directly:

```bash
git clone https://github.com/y2gcoder/spring-boot-kotlin-template.git my-project
cd my-project
```

### 2. Set up the ktlint pre-commit hook

```bash
./gradlew addKtlintFormatGitPreCommitHook
```

### 3. Run the application

```bash
./gradlew bootRun
```

Docker Compose will automatically start a PostgreSQL container in development.

### 4. Run tests

```bash
./gradlew test
```

## Project Structure

```
.
├── build.gradle.kts                # Build configuration with version catalog
├── gradle/libs.versions.toml       # Centralized dependency versions
├── compose.yaml                    # Docker Compose for local PostgreSQL
├── .github/workflows/ci.yaml       # CI pipeline (ktlint + test)
├── .editorconfig                   # Editor code style settings
└── src
    ├── main
    │   ├── kotlin/io/y2gcoder/springboot/
    │   │   └── SpringBootKotlinTemplateApplication.kt
    │   └── resources/
    │       └── application.yaml
    └── test
        └── kotlin/io/y2gcoder/springboot/
            ├── SpringBootKotlinTemplateApplicationTests.kt
            ├── TestSpringBootKotlinTemplateApplication.kt
            └── TestcontainersConfiguration.kt
```
