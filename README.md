# Chess Engine

An original chess engine and playable chess application being developed from scratch in Java and Spring Boot. The project is also a practical way to learn backend development, testing, object-oriented design and version control.

## Current status

Early development. The Spring Boot application runs and exposes a status endpoint. The immutable chess piece model and encapsulated 8×8 Board support retrieving, placing, removing and replacing pieces, bounds checking, clearing and standard starting-position initialization. The board starts empty until explicitly initialized. Coordinate convention: row 0 = rank 8, column 0 = file a. Square abstraction, chess rules, gameplay and the computer opponent are not implemented yet.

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

16 tests cover the application context, controller/HTTP endpoint, piece color/type, and board operations, coordinate boundaries, starting position and reset. All 16 passed in the learner's latest reported local run on 29 December 2026 (0 failures, errors or skips). Feature commit `e5402d1` verified on GitHub; not independently rerun.

## Roadmap

- [x] Initialize Spring Boot project and Git repository.
- [x] Add a status REST endpoint and automated tests.
- [x] Model chess pieces and colors.
- [x] Model board, row/column convention, starting position and reset.
- [ ] Refactor readability and implement Square/algebraic coordinate conversion.
- [ ] Implement moves, legal move validation and game rules.
- [ ] Expose game operations through REST APIs.
- [ ] Implement position evaluation and a basic search-based computer opponent.
- [ ] Build a playable web interface.
- [ ] Improve engine strength, testing and deployment.

MVP target: January 27, 2027. The date is a planning target, not a release guarantee. Later product features will be chosen after the core game works.

## Project documentation

- [Development progress](DEVELOPMENT_PROGRESS.md) — milestones and the next task.
- [Learning log](LEARNING_LOG.md) — concepts, mistakes and revision questions.
- [Master development plan](CHESS_ENGINE_MASTER_PLAN.md) — architecture, daily roadmap and AI handover.
- [Daily checklist](CHESS_ENGINE_DAILY_CHECKLIST.md) — milestone tracking.
