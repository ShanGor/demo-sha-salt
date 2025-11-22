# Repository Guidelines

## Project Structure & Module Organization
Spring Boot 4 WebFlux + R2DBC app targeting Java 21. Source code belongs in `src/main/java`, configuration in `src/main/resources` (currently `application.properties` seeds the app name), and tests in `src/test/java`. Maven coordinates live in `pom.xml`; wrapper scripts `mvnw`/`mvnw.cmd` keep builds reproducible. Add extra assets (SQL seeds, JSON fixtures) under `src/test/resources` to keep runtime configuration lean.

## Build, Test, and Development Commands
- `./mvnw clean verify` — full build with unit/integration tests and packaging.
- `./mvnw test` — run test suite only; use while iterating.
- `./mvnw spring-boot:run` — start the reactive API locally; honors `application.properties` overrides.
- `JAVA_TOOL_OPTIONS="..."`
 and profile flags (`-Dspring.profiles.active=dev`) can tailor local runs without changing committed config.

## Coding Style & Naming Conventions
Follow standard Java 21 conventions: 4-space indentation, UTF-8 source, descriptive class names in `PascalCase`, methods in `camelCase`, constants in `UPPER_SNAKE_CASE`. Keep controllers/handlers under `...web` packages, services under `...service`, and data access under `...repository`. Prefer constructor injection; avoid field injection. Keep reactive flows non-blocking—use `Mono`/`Flux`, and prefer `flatMap`/`map` over `block()`. If you add format/lint tooling, integrate via Maven plugins and include usage in this guide.

## Testing Guidelines
Use JUnit 5 + Spring Boot test starters already declared. Name test classes `*Tests` and co-locate with the package under `src/test/java`. Favor WebTestClient for HTTP-facing code and R2DBC test utilities for data layers. Include negative-path tests (timeouts, validation errors) and reactive expectations (e.g., `.expectNextMatches`, `.verifyComplete`). Aim for meaningful coverage on controllers, services, and repository boundaries; add regression tests before fixing bugs.

## Commit & Pull Request Guidelines
Keep commits focused and written in imperative mood (e.g., `Add reactive handler for /users`). If adopting a convention, prefer Conventional Commits (`feat:`, `fix:`, `chore:`) to ease changelog generation. Include brief rationale in the body when behavior changes. For PRs: describe the change, list test commands run, call out any new config/env vars, and link issues or tickets. Add screenshots or cURL samples for API surface changes when helpful. Avoid committing secrets; use environment variables or profile-specific properties.
