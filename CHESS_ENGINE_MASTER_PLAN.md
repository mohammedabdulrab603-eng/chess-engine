# Chess Engine — Master Development Plan and AI Handover

Abdul Rab | Started 28 December 2026 | Target deployment 27 January 2027
Repository: https://github.com/mohammedabdulrab603-eng/chess-engine

## Objective
Build an original chess engine and deploy a playable web application for the software engineering portfolio. Learn by implementation. Budget ₹0; verify hosting availability before committing to a provider. Target 2–3 hours development daily (60–90 hours), alongside 2–3 hours DSA and job applications. January 27 is an ambitious target, not a guarantee.

MVP: standard board, legal chess moves, human vs human locally and human vs computer, game outcome detection, REST API, browser interface, tests and public deployment. No Stockfish or external engine for core logic. Defer accounts, online matchmaking, persistence, advanced optimization, elaborate UI and explainable moves. Deploy an explicitly labelled preview earlier if useful. Resume claims must match verified features.

## Verified checkpoint — Dec 28, 2026
- Java 21, Spring Boot 4.2.1, Maven Wrapper, Spring Web MVC, JUnit, MockMvc, VS Code, Windows PowerShell.
- Work from the root of your local repository.
- Base package `com.abdulrab.chessengine`, main class `ChessEngineApplication`.
- `controller/ChessController.java`: GET `/api/chess/status` returns `Chess engine is running!`.
- Tests: `ChessEngineApplicationTests`, `ChessControllerTest`, `ChessControllerIntegrationTest`, plus `model/PieceTest`. Last reported run 22:07:35 IST: 5 passed, zero failures/errors/skips, 6.096 seconds.
- Initial commit `bcef17a`; feature commit `bd9c0fe`; documentation commits `d96b67a`, `cbc3497`, `ad6fa42` previously verified on GitHub. Local sync was observed before the piece commit. Piece-model commit `cf91c3c` verified on GitHub main.
- README.md, LEARNING_LOG.md, DEVELOPMENT_PROGRESS.md exist remotely. Color, PieceType and Piece are implemented in `model/`; PieceTest checks both getters. Coordinates, board and moves are pending. This plan supersedes provisional schedules, not factual history.
- Before coding, inspect `git status`, `git log --oneline -5`, source and progress files. If locally created documentation copies are still empty and untracked, remove only those empty copies before `git pull --ff-only`. Never discard nonempty work. Run `.\mvnw.cmd test`.

## Proposed architecture — confirm incrementally
```
com.abdulrab.chessengine
  model/        Piece, PieceType, Color (implemented); Square, Board, Move, GameState (proposed)
  rules/        attack detection, pseudo-legal and legal move generation
  engine/       evaluation and search
  service/      game sessions and synchronization
  controller/   REST endpoints
  dto/          request/response records
  exception/    HTTP error mapping
resources/static/  HTML, CSS, JavaScript
```
Except for Piece, PieceType, Color and the existing controller, names are proposed, not existing files. Keep domain independent of Spring. Avoid premature abstractions. Start with 8x8 array, row 0 = rank 8, column 0 = file a; white moves toward decreasing row. Confirm convention before implementation. Consider immutable piece value, enums for type/color, null for empty square, board encapsulates array. Location belongs to board rather than duplicated mutable piece state. Game state includes side to move, castling rights, en passant target, halfmove clock, fullmove number, repetition history. Define copy/apply semantics; copying is acceptable initially. Search must not mutate live game. Convert algebraic coordinates at boundary.

## Rules and acceptance criteria
1. Board and coordinates: all 64 squares, 32 pieces, correct king/queen positions and empty middle ranks.
2. Pseudo-legal moves: knight, sliding pieces, king, pawn pushes/captures/double push. Boundaries, blockers, own pieces, no king capture.
3. Attack detection separate from legal moves; pawn attacks differ from pushes; pinned pieces may still attack squares for king safety.
4. Apply moves to copied state, filter moves leaving own king attacked, reject adjacent kings.
5. Castling: update rights on king/rook move or rook capture; correct rook, empty path, no castling out of, through or into check.
6. En passant: only immediately after qualifying double push; remove captured pawn; test discovered-check case.
7. Promotion: Q/R/B/N including capture promotion.
8. Checkmate and stalemate; repetition identity includes side, castling rights and effective legal en passant. Distinguish claimable threefold/50-move from automatic fivefold/75-move draws. Handle common insufficient-material cases. Document unsupported uncommon dead positions or draw claim procedures; do not claim full FIDE compliance if incomplete.
9. Perft from starting position: depths 1–3 = 20, 400, 8902; depth 4 = 197281 optional. Perft validates move generation, not draw rules. Add targeted special-move fixtures. FEN parser optional for fixtures.

## API and UI — provisional contract
| Method/path | Purpose |
|---|---|
| GET /api/chess/status | Existing endpoint |
| POST /api/games | Create game with mode |
| GET /api/games/{id} | Retrieve state |
| POST /api/games/{id}/moves | Submit from/to/promotion and expected version |
| POST /api/games/{id}/engine-move | Request computer move |
| DELETE /api/games/{id} | Release session, optional |

Return game ID, board, turn, status, version and legal moves as needed. 201 create, 200 successful read/move, 400 malformed request, 404 missing game, 409 stale version/invalid game state; choose consistent illegal move response. Server validates every move. UUID and in-memory sessions initially; disclose restart loss. Bound session count/lifetime and concurrent search, synchronize updates per game, do not expose exceptions or secrets. Same-origin static frontend avoids unnecessary CORS.

UI: responsive board, white at bottom, click/tap selection, legal targets, turn indicator, promotion chooser, outcome, restart and engine mode. Unicode or licensed piece assets. Disable input during computer turn; handle stale state/errors. Assistant can accelerate frontend boilerplate. Test mobile and desktop.

## Engine
Start material evaluation (pawn 100, knight/bishop ~300, rook 500, queen 900). Consistent score perspective, terminal handling before evaluation, draw zero, mate scores prefer faster mate and delay loss. Implement minimax/negamax, then alpha-beta. Compare pruned/unpruned results at small depths. Test forced capture, mate in one, stalemate, legal move output and deterministic tie-breaking. Start depth 2–3, measure runtime, cap depth/time and retain legal fallback. Never claim Elo without measurement. Later: piece-square tables, move ordering, iterative deepening, quiescence, transposition tables/Zobrist, bitboards, transparent tactical explanations. Connect minimax to AtCoder Deque max/min reasoning.

## Daily implementation schedule
| Day/date | Task | Acceptance gate |
|---|---|---|
| 1 Dec 28 | Foundation and piece model completed | 5 tests passed; remote commit verified |
| 2 Dec 29 | Coordinate/square model; piece/color already complete | Coordinate and piece tests |
| 3 Dec 30 | Board and starting position | 32 pieces, correct ranks |
| 4 Dec 31 | Move value, knight/king pseudo-moves | Boundary and occupancy tests |
| 5 Jan 1 | Sliding moves | Blockers/captures tested |
| 6 Jan 2 | Pawn moves; AI handover | Push tested code and updated logs |
| 7 Jan 3 | Attack detection | Pawn/slider/king tests |
| 8 Jan 4 | Apply/copy, king safety | Pinned moves and self-check rejected |
| 9 Jan 5 | Castling | Rights and attacked path tests |
| 10 Jan 6 | En passant | Expiry and discovered check tests |
| 11 Jan 7 | Promotion | Four choices and captures |
| 12 Jan 8 | Checkmate/stalemate | Terminal fixtures |
| 13 Jan 9 | Draw state/repetition | Clock and repetition tests |
| 14 Jan 10 | Perft and regression | 20/400/8902 nodes |
| 15 Jan 11 | Game service, DTO | Create/retrieve games |
| 16 Jan 12 | Move API | Valid/invalid/stale request tests |
| 17 Jan 13 | Evaluation and minimax | Deterministic fixtures |
| 18 Jan 14 | Alpha-beta, terminal scoring | Equivalent search results |
| 19 Jan 15 | Engine API and limits | Legal response, bounded runtime |
| 20 Jan 16 | Browser board layout | Render state correctly |
| 21 Jan 17 | Move selection/API integration | Human vs human playable |
| 22 Jan 18 | Promotion/status/restart | Complete interaction flow |
| 23 Jan 19 | Human vs engine UI | Full game flow |
| 24 Jan 20 | Integration/regression | Automated tests and manual games |
| 25 Jan 21 | Deployment preparation | JAR/container runs locally |
| 26 Jan 22 | Verify free hosting, deploy preview | Public HTTPS if available |
| 27 Jan 23 | Mobile/production smoke tests | Public UI and API verified |
| 28 Jan 24 | Fixes/documentation | Limitations disclosed |
| 29 Jan 25 | Buffer/performance | Bounded latency/resources |
| 30 Jan 26 | Release candidate | Clean build and smoke tests |
| Jan 27 | Release target | Tag v1.0 if gates met, otherwise preview |

Adjust daily; defer polish rather than correctness. This more granular schedule supersedes earlier rough weekly estimates. No guarantee of free always-on hosting; if unavailable, publish reproducible local demo and revisit hosting, without claiming public deployment.

## Testing, Git and deployment
- Run `.\mvnw.cmd test` after meaningful changes; `.\mvnw.cmd clean verify` before release.
- Inspect `git status`, `git diff`, stage relevant files, inspect `git diff --cached`, commit with feat/fix/test/docs/refactor prefix, push. Pull before edits if remote changed. Never force push or discard work without authorization.
- Keep target/, credentials and machine-specific files out of Git. For Linux wrapper check executable bit (`git update-index --chmod=+x mvnw`) or use `bash mvnw`.
- Package JAR using wrapper, run with Java 21. Environment-configurable port if host requires it (`server.port=${PORT:8080}`). Docker only if useful. Verify host terms, resource limits and HTTPS. No paid services without approval.
- Release gate: tests green, legal move regression, bounded engine latency, mobile/desktop UI, public URL verified externally, README accurate, known limitations, release tag.

## Copy this prompt into a new AI chat
You are my Java/Spring Boot development mentor. I am a 2026 IT graduate practicing DSA in Java, comfortable with basic/intermediate Java but new to Spring Boot. I want to build this chess engine myself and deploy an MVP by Jan 27, 2027. Read this master plan, DEVELOPMENT_PROGRESS.md, LEARNING_LOG.md and actual repository source. Latest verified code and progress log are source of truth; never invent completed work. Start at first unfinished task. Teach concepts when needed, ask me to reason about design, give small tasks and skeletons, allow independent attempts, review code and offer hints/counterexamples before full solutions. If unfamiliar with a framework concept, explain plainly with a minimal example. I own core chess logic/backend; accelerate repetitive frontend/configuration. Do not dump the entire project. Ask concise revision questions without needless delays. Use Java 21 and actual Spring Boot version in pom.xml. Preserve tests and Git history. Test and commit meaningful milestones. Keep progress portable. Never claim edits or pushes unless verified. If unable to access GitHub, ask for relevant source/output, not credentials. Keep budget zero and protect DSA/job search time.

## Session update template
Append to DEVELOPMENT_PROGRESS.md and LEARNING_LOG.md: date/day, start/end and focused time if known; tasks completed; files changed; decisions/reasons; test command/result; commit SHA and push verification; concepts, mistakes, revision questions and assistance level; outstanding bugs; exact next small task and paths; schedule changes/risks.

Jan 2 handover: ensure docs current, latest code pushed, tests green, next task explicit. Provide repo URL and docs to new AI; share source/logs if it cannot access GitHub. Keep local copies independent of AI memory.

## Immediate next task — Day 2, Dec 29
Day 1 is complete. First synchronize documentation (`git pull --ff-only`) and review `git status`. Briefly revise enums, constructors, getters and AAA tests. Then discuss coordinate convention and whether to use a Square value or row/column integers. Implement and test the agreed coordinate representation independently. Begin the Board class with an 8×8 array if time permits. Piece stores identity only; the board owns location. Do not rebuild Piece or jump to movement or Spring services yet. Update logs with actual results.
