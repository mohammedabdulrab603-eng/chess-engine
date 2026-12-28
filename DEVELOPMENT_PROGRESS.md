# Development Progress

## Project

Chess Engine — original Java chess engine and Spring Boot backend, with a playable interface and distinct product features as longer-term goals.

Started: 28 December 2026.

## Day 1 — completed

- [x] Confirm Java 21 and Git are installed.
- [x] Generate the Spring Boot 4.2.1 Maven project.
- [x] Run the Maven Wrapper and initial application test.
- [x] Initialize local Git repository and push to GitHub.
- [x] Start the Spring Boot application.
- [x] Create `ChessController` in the controller subpackage.
- [x] Implement and manually verify `GET /api/chess/status`.
- [x] Write and pass a controller unit test.
- [x] Write and pass a MockMvc integration test.
- [x] Commit and push the status endpoint and tests.
- [x] Document the project's current state and learning progress.
- [x] Implement standalone Color and PieceType enums in model package.
- [x] Implement Piece with private final enum fields, constructor and getters.
- [x] Write two Piece unit tests and pass all five tests.
- [x] Commit and push the piece model; remote source verified.
- [x] Update roadmap and checklist.

### Verified checkpoint

- Branch: `main`.
- Initial commit: `bcef17a` — chore: initialize Spring Boot chess engine project
- First feature commit: `bd9c0fe` — feat: add chess status endpoint with automated tests
- Piece-model commit: `cf91c3c` — feat:create piece and piecetype (verified on GitHub main).
- Last reported local test run: 28 December 2026, 22:07:35 IST; 5 tests run, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS in 6.096 s.
- Original Day 1 foundation completed; piece/color part of Day 2 completed ahead of schedule. Coordinates and board remain unfinished.
- Endpoint: `GET http://localhost:8080/api/chess/status`
- Response: `Chess engine is running!`

### Existing source structure

```text
src/
  main/
    java/com/abdulrab/chessengine/
      ChessEngineApplication.java
      controller/
        ChessController.java
      model/
        Color.java
        PieceType.java
        Piece.java
    resources/
      application.properties
  test/
    java/com/abdulrab/chessengine/
      ChessEngineApplicationTests.java
      ChessControllerTest.java
      ChessControllerIntegrationTest.java
      model/
        PieceTest.java
pom.xml
mvnw
mvnw.cmd
```

## Day 2 — next session

Continue the chess model. Piece, Color and PieceType already exist and are tested; do not rebuild them. No Square, Board, move logic, or game API exists yet.

1. Briefly revise enums, constructor/getters and AAA unit testing.
2. Agree on coordinate convention: proposed row 0 = rank 8, column 0 = file a; white moves toward decreasing row. Ask the learner how to map a square to array indices and how to handle an empty square.
3. Decide whether to use a Square value or direct row/column indices, then implement and test the agreed representation.
4. Start Board and its encapsulated 8×8 array if time permits. Implement standard starting position, verify 32 pieces, both colors, king/queen placement and empty middle ranks.
5. Run `.\mvnw.cmd test` and commit meaningful milestones. Do not mark Day 2 coordinate work or Day 3 board work complete before testing.

Use plain Java for the chess rules/domain layer so it can be tested independently of Spring. Introduce Spring services, dependency injection, request/response objects and more HTTP endpoints when the model needs them.

## Subsequent milestones (provisional)

MVP public deployment target: 27 January 2027. See CHESS_ENGINE_MASTER_PLAN.md and CHESS_ENGINE_DAILY_CHECKLIST.md. The actual implementation and test evidence take precedence over the schedule.

| Phase | Goal | Development concepts |
| --- | --- | --- |
| 1 | Board, pieces and starting position | Classes, enums, encapsulation, unit tests |
| 2 | Movement and complete legal chess rules | Domain logic, validation, edge cases, automated tests |
| 3 | Game session REST API | Services, dependency injection, DTOs, JSON, GET/POST, error handling |
| 4 | Basic chess engine | Evaluation functions, minimax/negamax, alpha-beta pruning |
| 5 | Playable web app | Browser UI, backend integration, game state |
| 6 | Polish, deploy and differentiate | Performance, persistence if needed, deployment, usability |

Special rules such as castling, en passant, promotion, checks, checkmate and draws must be implemented and tested before claiming a complete chess game. Product differentiation and monetization remain open decisions.

## Working agreement for future tutoring sessions

The learner is Abdul Rab, comfortable with Java and actively practicing DSA, but a beginner in Spring Boot. The goal is to build the project himself while learning by doing.

- Teach concepts at the point where the project needs them.
- Ask relevant questions and allow independent attempts.
- Prefer progressive hints and small coding tasks over dumping complete implementations.
- Review submitted code, explain bugs, and verify behavior with tests.
- Preserve the Git workflow: test, inspect changes, commit meaningful milestones, push.
- Update this file and the learning log after meaningful progress.
- Avoid claiming unfinished features are implemented.

To resume in a new chat or another AI assistant, provide this file, the learning log, and the current repository source. Begin from the first unfinished milestone, check the actual Git state, and continue with the mentoring approach.
