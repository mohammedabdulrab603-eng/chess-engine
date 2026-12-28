# Chess Engine

An original chess engine and playable chess application being developed from scratch in Java and Spring Boot. The project is also a practical way to learn backend development, testing, object-oriented design and version control.

## Current status

Early development. The Spring Boot application runs, exposes a status endpoint and has automated tests. Chess rules, gameplay and the computer opponent are not implemented yet.

## Technology

- Java 21
- Spring Boot 4.2.1 and Spring Web MVC
- Maven Wrapper
- JUnit 5 and MockMvc
- Git and GitHub

## Run locally

Requirements: JDK 21 and internet access for the first Maven dependency download. A separate Maven installation is not required.

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Open http://localhost:8080/api/chess/status

Expected HTTP 200 response:

```text
Chess engine is running!
```

To stop the server, press Ctrl+C.

## Run automated tests

```powershell
.\mvnw.cmd test
```

On Linux/macOS use `./mvnw test`.

The initial three tests cover the application context, the controller's return value and the HTTP endpoint.

## Roadmap

- [x] Initialize Spring Boot project and Git repository.
- [x] Add a status REST endpoint and automated tests.
- [ ] Model chess pieces, board and starting position.
- [ ] Implement moves, legal move validation and game rules.
- [ ] Expose game operations through REST APIs.
- [ ] Implement position evaluation and a basic search-based computer opponent.
- [ ] Build a playable web interface.
- [ ] Improve engine strength, testing and deployment.

Later product features will be chosen after the core game works.

## Project documentation

- [Development progress](DEVELOPMENT_PROGRESS.md) — milestones and the next task.
- [Learning log](LEARNING_LOG.md) — concepts, mistakes and revision questions.
