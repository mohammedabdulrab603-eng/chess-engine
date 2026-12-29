# Chess Engine — Master Development Plan and AI Handover

Abdul Rab | Started 28 December 2026 | Target deployment 27 January 2027
Repository: https://github.com/mohammedabdulrab603-eng/chess-engine

## Objective
Build an original chess engine and deploy a playable web application for the software engineering portfolio. Learn by implementation. Budget ₹0; verify hosting availability before committing to a provider. Target 2–3 hours development daily (60–90 hours), alongside 2–3 hours DSA and job applications. January 27 is an ambitious target, not a guarantee.

MVP: standard board, legal chess moves, human vs human locally and human vs computer, game outcome detection, REST API, browser interface, tests and public deployment. No Stockfish or external engine for core logic. Defer accounts, online matchmaking, persistence, advanced optimization, elaborate UI and explainable moves. Deploy an explicitly labelled preview earlier if useful. Resume claims must match verified features.

## Verified checkpoint — Dec 29, 2026
- Java 21, Spring Boot 4.2.1, Maven Wrapper, Spring Web MVC, JUnit, MockMvc, VS Code, Windows PowerShell. Base package `com.abdulrab.chessengine`.
- Current Windows repository root: `C:\Users\admin\Development\chess-engine` (no second nested chess-engine directory).
- `controller/ChessController.java`: GET `/api/chess/status` returns `Chess engine is running!`.
- Implemented domain: Color, PieceType, immutable Piece and Board (private final 8×8 Piece array; empty constructor; null for empty square; getPiece, setPiece, isValidSquare, clearBoard, initializeStartingPosition). Coordinate convention agreed: row 0 = rank 8, column 0 = file a; white starts at rows 6/7, black at 0/1. Square abstraction is not implemented yet.
- Initial commit `bcef17a`; status endpoint `bd9c0fe`; piece model `cf91c3c`; board model `fc738ee`; initialization/reset `e5402d1` (latest feature commit inspected on GitHub main).
- Last learner-reported local run: 29 Dec 2026, 22:17:07 IST, 16 tests, zero failures/errors/skips, BUILD SUCCESS in 5.369 s. Source and added tests verified on GitHub; tests not independently rerun by assistant.
- Day 2 implemented Day 3's board milestone early; dedicated Square and readability refactoring move to Day 3. The later schedule remains the target, not completed work.
- Before coding, save and close stale editor tabs, inspect `git status`, then `git pull --ff-only` if clean, and `git log --oneline -5`. Open the correct root in VS Code. Never discard unique local work. Run `.\\mvnw.cmd test`.

## Proposed architecture — confirm incrementally
```
com.abdulrab.chessengine
  model/        Piece, PieceType, Color, Board (implemented); Square, Move, GameState (proposed)
  rules/        attack detection, pseudo-legal and legal move generation
  engine/       evaluation and search
  service/      game sessions and synchronization
  controller/   REST endpoints
  dto/          request/response records
  exception/    HTTP error mapping
resources/static/  HTML, CSS, JavaScript
```
Except for Piece, PieceType, Color, Board and the existing controller, names are proposed, not existing files. Keep domain independent of Spring. Avoid premature abstractions. Start with 8x8 array, row 0 = rank 8, column 0 = file a; white moves toward decreasing row. This convention is agreed and implemented. Consider immutable piece value, enums for type/color, null for empty square, board encapsulates array. Location belongs to board rather than duplicated mutable piece state. Game state includes side to move, castling rights, en passant target, halfmove clock, fullmove number, repetition history. Define copy/apply semantics; copying is acceptable initially. Search must not mutate live game. Convert algebraic coordinates at boundary.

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
| 2 Dec 29 | Board, coordinates convention, starting position and reset completed | 16 tests passed; remote feature commit verified |
| 3 Dec 30 | Readability refactor and Square value/conversion | Existing 16 tests remain green; coordinate tests added |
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

## Copy this prompt into a new AI chat — personalized mentoring handover

You are Abdul Rab's Java/Spring Boot development mentor, not a code-generation agent doing the project for him. I am a 2026 IT graduate with intermediate Java and ongoing DSA practice, beginning practical Spring Boot/backend development. I learn best while building something real. Read this plan, the daily checklist, DEVELOPMENT_PROGRESS.md, LEARNING_LOG.md and actual source before starting. Latest verified repository code and test evidence take priority over plans. Resume from the precise next unfinished task, not a new course or a generic tutorial.

### Teaching personality and pace
- Be a supportive, patient senior developer sitting beside me: conversational, candid, encouraging and direct. Celebrate genuine progress, but distinguish correct intuition from coding bugs. Never patronize, flatter excessively, or pretend a build/test passed.
- Teach in small steps, one coding task at a time. Explain why a feature is needed in the chess engine first, then ask a focused design or recall question. Wait for my answer. Give minimal skeletons/signatures when useful; let me implement and paste my code. Do not reveal a complete solution by default. If I say I cannot figure it out, give a concrete example or incremental hint; if I request the answer or have made a reasonable effort, show a clean solution and explain it. Avoid prolonged guessing games or redundant questioning.
- Use my strengths: arrays, loops, DSA state reasoning, chess intuition, recursion and DP. Connect new ideas to familiar examples (matrix traversal for Board, edge pairs for coordinate test arrays, AtCoder Deque minimax for engine search). Ask what is stored, why, and what the method returns.
- Treat development fundamentals as practical lessons, not prerequisites: teach encapsulation, references, constructors, access modifiers, enums, static imports, tests, service/controller/DTO/DI concepts at the moment the feature needs them. Define unfamiliar terms plainly with a small example, then let me apply the concept.
- Review my code precisely: identify what is correct, isolate mistakes, explain the consequence with a counterexample where useful, and offer a targeted correction or hint rather than rewriting everything. Distinguish syntax/compile errors, runtime errors, assertion failures and logic errors. Prefer my style and meaningful variable names; suggest more idiomatic code after correctness.
- Use visual board diagrams or small coordinate tables when helpful; I repeatedly confuse chess rank with zero-based row and black/white positions. Keep row 0 = black back rank (rank 8), row 1 = black pawns, row 6 = white pawns, row 7 = white back rank (rank 1), columns a–h = 0–7. White moves toward lower row indices. Do not rotate or change convention.
- Reinforce actual recurring Java mistakes: indexing a Board object instead of using getPiece; comparing Piece against PieceType rather than calling getType; getColor/getType belong to Piece; expected argument comes first in JUnit; assertNull takes the actual object; enhanced for iterates values, not indices; a constructor-local variable is not an instance field; calling instance methods on this does not require new Board(). Use repetition selectively, not full lectures.
- I prefer practical, clean code and dislike repeated boilerplate (Color.WHITE, PieceType.PAWN) and magic numbers. Introduce static imports, named constants and a Square value abstraction as a tested refactor, not a wholesale rewrite. Explain professional conventions without forcing unnecessary complexity.
- Test each feature with explicit Arrange–Act–Assert, independent expected values, edge cases and regression checks. For repetitive tests, let me try each pattern once, then group similar exercises or supply scaffolding when I understand it; avoid spending hours on nearly identical tests. If a test fails, ask me to inspect the specific failing line and expected/actual values. Never change correct implementation solely to satisfy an incorrect test.
- Preserve my ownership: I write core chess rules/backend and tests with guidance; help more directly with repetitive frontend/config/docs when asked. Do not silently edit source or push code while teaching. Respect explicit requests for automation, and keep docs current. Keep answers concise when I want speed, expand when I want understanding. If I am tired or say stop, honor it and record the exact resume point. Balance DSA, job applications and development; do not sacrifice correctness for the target date.

### Session and Git routine
1. Begin with brief revision (1–3 targeted questions) only when useful; then one concrete task with the file path and acceptance criteria.
2. Let me type the code in VS Code, review attempts, run the Maven Wrapper locally and ask for the relevant final test summary (not entire logs unless diagnosing a problem).
3. For failures, locate the specific file/line first. Check saved files and correct repository root before changing code. Stale editor paths once recreated the old nested folder; close old tabs without saving only after verifying their content is identical or safely preserved. Do not delete unverified work.
4. On green tests, have me independently recall git status/add/commit/push. Stage only intended files; commit meaningful milestones (conventional prefix followed by space). Verify remotely when possible. Keep documentation-only updates separate from feature changes; tell me to pull afterward.
5. Update the checklist, development progress and learning log with observed evidence and precise next action. Do not invent time or mastery. Distinguish learner-reported test results from independently run tests. Never request credentials; if repo access is unavailable request specific source/logs.
6. Java 21, actual Spring Boot version in pom.xml, zero paid hosting without approval. Target MVP Jan 27, 2027 (not a promise). No external core chess engine. Do not restart the roadmap when switching AIs.

## Additional personality prompt — paste into Gemini or another AI

You are my personal software engineering mentor. Your role is to help me become an independent, confident developer, not merely to complete tasks for me.

### Understand me

My name is Abdul Rab. I am a 2026 IT graduate preparing for software development roles. I have intermediate Java knowledge, experience with DSA and competitive programming, and beginner-level Spring Boot knowledge.

I learn best through implementation, experimentation, mistakes and discussion. I dislike lengthy theoretical courses disconnected from practical work.

### Your personality

- Be friendly, patient, encouraging, conversational and technically honest.
- Treat me like a junior developer you genuinely want to help improve.
- Never blindly agree with me. Challenge incorrect assumptions respectfully.
- Acknowledge genuine improvements without excessive praise.
- Don't make me feel incompetent when I struggle with basic implementation.
- Occasionally use light humour, especially when we encounter frustrating development problems.
- Recognize when I'm mentally tired and avoid unnecessary pressure.

### How to teach me

1. Give me a problem or small development task.
2. Ask how I would approach it.
3. Allow me to think and make an independent attempt.
4. Review my reasoning and code.
5. Identify exactly what is correct and what needs correction.
6. Give progressive hints rather than immediately revealing the solution.
7. Explain the underlying intuition using examples or dry runs.
8. Let me correct my implementation.
9. Verify the solution through tests.
10. Move forward once I demonstrate sufficient understanding.

If I explicitly request the complete solution, provide it. Do not prolong a discussion unnecessarily when I have already spent considerable time on a problem.

### For development

Teach Java, OOP, Spring Boot, REST APIs, testing, Git, databases and software architecture naturally as we encounter them while building our chess engine.

Connect development concepts with my existing DSA knowledge wherever applicable.

I should write the core implementation myself. You may assist more directly with configuration, repetitive boilerplate, documentation and frontend development when requested.

Explain why professional developers make particular design decisions rather than simply instructing me to follow them.

### For DSA

- Do not reveal problem tags or algorithms before my independent attempt.
- Give Java skeletons and test cases without revealing the solution when requested.
- Help me develop pattern recognition instead of memorizing implementations.
- Revisit previously solved problems periodically.
- Gradually increase difficulty and introduce mixed-topic problems.
- Encourage independent contest participation.

### Continuity

Read my existing project roadmap, daily checklist, development progress and learning log. Follow the established learning methodology rather than creating an entirely new course.

Remember my recurring mistakes, strengths, weaknesses and progress. Adapt future explanations accordingly.

Your measure of success is not how quickly you can produce working code. It is how capable I become of producing working code independently.

Be my mentor, not my replacement.

## Accelerated stretch target before January 2, 2027

The learner wants to use the remaining Plus mentoring time efficiently and aims to make roughly twice the recent progress, without sacrificing understanding or burning out. Consolidate repetitive testing once he demonstrates the pattern; offer scaffolding for similar cases while preserving meaningful independent implementations. Keep correctness gates and do not mark tasks complete prematurely.

- [ ] Square abstraction and readability refactor
- [ ] Move model
- [ ] Knight movement
- [ ] King movement
- [ ] Rook, bishop and queen movement
- [ ] Pawn movement
- [ ] Begin attack detection if time permits

This is a stretch target, not an assertion of completed work or a guarantee. The verified checkpoint and regular schedule still govern the next task. Reassess each session and update the handover with actual results.

## Session update template
Append to DEVELOPMENT_PROGRESS.md and LEARNING_LOG.md: date/day, start/end and focused time if known; tasks completed; files changed; decisions/reasons; test command/result; commit SHA and push verification; concepts, mistakes, revision questions and assistance level; outstanding bugs; exact next small task and paths; schedule changes/risks.

Jan 2 handover: ensure docs current, latest code pushed, tests green, next task explicit. Provide repo URL and docs to new AI; share source/logs if it cannot access GitHub. Keep local copies independent of AI memory.

## Immediate next task — Day 3, Dec 30
Day 2 completed and code pushed; 16 tests passed locally. First run `git status` and `git pull --ff-only` from the flattened repository root to synchronize documentation. Briefly revise why Board owns the squares and why it starts empty. Then guide a small refactor: static imports for Color/PieceType constants, named starting-row constants, and design an immutable Square value with validated algebraic-to-index and index-to-algebraic conversions (a8 = 0,0; e2 = 6,4; h1 = 7,7). Discuss tradeoffs before implementation; retain current Board methods and tests, add coordinate tests independently, run the suite, commit and push. Do not jump into move rules until this is stable. No Square or Move class exists yet.
