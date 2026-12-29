# Chess Engine — Daily Development Checklist

Companion to CHESS_ENGINE_MASTER_PLAN.md. Target: January 27, 2027. Dates are targets; never tick unfinished work.

Day 1 foundation and piece model are complete. Day 2 finished the board and starting-position milestone ahead of schedule; the dedicated Square abstraction and readability refactor are next.

## 1 Dec 28 — Foundation and piece model completed
- [x] Implement planned milestone.
- [x] Acceptance: All 5 tests passed.
- [x] Verify tests and commit/push milestone.
- [x] Update progress and learning notes.
- [x] **Day complete**

Evidence: bd9c0fe (status endpoint), cf91c3c (piece model, remote verified); 5 tests passed 28 Dec at 22:07:35 IST. Actual completion: 28 Dec 2026.

## 2 Dec 29 — Board, starting position and reset (completed)
- [x] Agree row/column coordinate convention.
- [x] Implement encapsulated 8×8 Board, get/set and bounds checking.
- [x] Write six Board unit tests.
- [x] Implement clearBoard and standard 32-piece starting position.
- [x] Verify pawns, back ranks, empty squares, clear and restart with five more tests.
- [x] Flatten local repository directory and resolve stale editor duplicate.
- [x] Verify tests and commit/push milestone.
- [x] Update progress and learning notes.
- [x] **Day complete**

Evidence: fc738ee (board model), e5402d1 (initialization/reset), latest feature commit verified on GitHub. Learner-reported 16 tests passed on Dec 29 at 22:17:07 IST, 5.369 s. Actual completion: Dec 29, 2026. Next: Day 3 refactor and Square.

## 3 Dec 30 — Readability refactor and Square model
- [ ] Synchronize documentation and verify clean working tree.
- [ ] Discuss static imports and named starting-row constants; refactor without changing behavior.
- [ ] Design immutable Square and validated algebraic/array coordinate conversion.
- [ ] Add coordinate tests; retain existing 16 passing tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 4 Dec 31 — Move value, knight/king pseudo-moves
- [ ] Implement planned milestone.
- [ ] Acceptance: Boundary and occupancy tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 5 Jan 1 — Sliding moves
- [ ] Implement planned milestone.
- [ ] Acceptance: Blockers/captures tested.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 6 Jan 2 — Pawn moves; AI handover
- [ ] Implement planned milestone.
- [ ] Acceptance: Push tested code and updated logs.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 7 Jan 3 — Attack detection
- [ ] Implement planned milestone.
- [ ] Acceptance: Pawn/slider/king tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 8 Jan 4 — Apply/copy, king safety
- [ ] Implement planned milestone.
- [ ] Acceptance: Pinned moves and self-check rejected.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 9 Jan 5 — Castling
- [ ] Implement planned milestone.
- [ ] Acceptance: Rights and attacked path tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 10 Jan 6 — En passant
- [ ] Implement planned milestone.
- [ ] Acceptance: Expiry and discovered check tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 11 Jan 7 — Promotion
- [ ] Implement planned milestone.
- [ ] Acceptance: Four choices and captures.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 12 Jan 8 — Checkmate/stalemate
- [ ] Implement planned milestone.
- [ ] Acceptance: Terminal fixtures.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 13 Jan 9 — Draw state/repetition
- [ ] Implement planned milestone.
- [ ] Acceptance: Clock and repetition tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 14 Jan 10 — Perft and regression
- [ ] Implement planned milestone.
- [ ] Acceptance: 20/400/8902 nodes.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 15 Jan 11 — Game service, DTO
- [ ] Implement planned milestone.
- [ ] Acceptance: Create/retrieve games.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 16 Jan 12 — Move API
- [ ] Implement planned milestone.
- [ ] Acceptance: Valid/invalid/stale request tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 17 Jan 13 — Evaluation and minimax
- [ ] Implement planned milestone.
- [ ] Acceptance: Deterministic fixtures.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 18 Jan 14 — Alpha-beta, terminal scoring
- [ ] Implement planned milestone.
- [ ] Acceptance: Equivalent search results.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 19 Jan 15 — Engine API and limits
- [ ] Implement planned milestone.
- [ ] Acceptance: Legal response, bounded runtime.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 20 Jan 16 — Browser board layout
- [ ] Implement planned milestone.
- [ ] Acceptance: Render state correctly.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 21 Jan 17 — Move selection/API integration
- [ ] Implement planned milestone.
- [ ] Acceptance: Human vs human playable.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 22 Jan 18 — Promotion/status/restart
- [ ] Implement planned milestone.
- [ ] Acceptance: Complete interaction flow.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 23 Jan 19 — Human vs engine UI
- [ ] Implement planned milestone.
- [ ] Acceptance: Full game flow.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 24 Jan 20 — Integration/regression
- [ ] Implement planned milestone.
- [ ] Acceptance: Automated tests and manual games.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 25 Jan 21 — Deployment preparation
- [ ] Implement planned milestone.
- [ ] Acceptance: JAR/container runs locally.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 26 Jan 22 — Verify free hosting, deploy preview
- [ ] Implement planned milestone.
- [ ] Acceptance: Public HTTPS if available.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 27 Jan 23 — Mobile/production smoke tests
- [ ] Implement planned milestone.
- [ ] Acceptance: Public UI and API verified.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 28 Jan 24 — Fixes/documentation
- [ ] Implement planned milestone.
- [ ] Acceptance: Limitations disclosed.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 29 Jan 25 — Buffer/performance
- [ ] Implement planned milestone.
- [ ] Acceptance: Bounded latency/resources.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## 30 Jan 26 — Release candidate
- [ ] Implement planned milestone.
- [ ] Acceptance: Clean build and smoke tests.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## Jan 27 — Release target
- [ ] Implement planned milestone.
- [ ] Acceptance: Tag v1.0 if gates met, otherwise preview.
- [ ] Verify tests and commit/push milestone.
- [ ] Update progress and learning notes.
- [ ] **Day complete**

Evidence: Commit: ___ | Tests: ___ | Actual completion date: ___ | Next task: ___

## AI handover verification

- [ ] Read master plan, checklist, DEVELOPMENT_PROGRESS.md and LEARNING_LOG.md.
- [ ] Inspect actual tracked files (`git ls-files`), working tree (`git status`), recent commits (`git log --oneline -5`) and pom.xml.
- [ ] Inspect source and tests for the next milestone; do not infer implementation from proposed architecture.
- [ ] Run or obtain current `.\mvnw.cmd test` output; reconcile discrepancies before ticking tasks.
- [ ] On January 2, push latest code and documentation, record exact next task and known bugs.

If the AI cannot access GitHub, upload a source archive made from the committed snapshot: `git archive --format=zip --output=chess-engine-handover.zip HEAD`. This excludes uncommitted work; provide relevant uncommitted changes separately. Review archive for secrets before sharing. Do not commit the ZIP. Never provide credentials.
