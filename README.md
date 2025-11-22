# Demo SHA Salt

Small Spring Boot 4 (WebFlux + R2DBC) starter targeting Java 21, with helpers for salted hashing and random password generation. Use this as a base for building reactive APIs that store or verify salted credentials.

## Project Layout
- `pom.xml` — Maven build; uses the provided wrapper.
- `src/main/java/com/example/demo` — application entrypoint and utilities (`RandomStringUtil`, `ShaUtil`, `PasswordUtil`).
- `src/main/resources` — app configuration (`application.properties`).
- `src/test/java/com/example/demo` — JUnit 5 tests for utilities.

## Prerequisites
- Java 21
- Maven Wrapper (included) — no global Maven install required

## Build & Run
- `./mvnw clean verify` — compile, run tests, and package.
- `./mvnw spring-boot:run` — start the app on port 8080 (default).
- If your environment blocks writes to the default Maven repo, use `./mvnw -Dmaven.repo.local=.m2 clean verify`.

## Configuration
Edit `src/main/resources/application.properties` for app-level settings (e.g., `spring.application.name=demo`). Add database properties there or via environment variables (`SPRING_R2DBC_URL`, `SPRING_R2DBC_USERNAME`, `SPRING_R2DBC_PASSWORD`) when you introduce persistence.

## Utility Usage
```java
// Generate a random password "salt.core" (5-char salt + '.' + 16-char core)
String password = PasswordUtil.generateRandomPassword();

// Persist only the hash; parsing and salting are handled inside hashPassword
String storedHash = PasswordUtil.hashPassword(password);

// Or hash arbitrary values with a given salt
String hash = ShaUtil.hashWithSalt("secret", "abcde");
```

## Testing
- `./mvnw test` — run the JUnit 5 suite.
- Tests cover deterministic hashing, salt handling, input validation, and random string formatting.

## Development Notes
- Stick to non-blocking patterns (`Mono`/`Flux`) if you add WebFlux handlers.
- Keep secrets out of source control; prefer env vars or profile-specific properties.
- Reimport Maven after dependency changes to refresh IDE test runners.
