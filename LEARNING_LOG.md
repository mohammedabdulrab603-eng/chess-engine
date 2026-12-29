# Learning Log

## Day 1 — 28 December 2026

### 1. Project setup and build tools

- JDK provides the Java compiler (`javac`) and runtime (`java`).
- Maven manages dependencies, compilation, testing and packaging.
- `pom.xml` describes dependencies, the Java version and build plugins.
- The Maven Wrapper (`mvnw`, `mvnw.cmd`, and `.mvn/wrapper/`) allows the project to use its configured Maven distribution without installing Maven separately.
- Spring Initializr generated the project with Java 21, Maven, JAR packaging and Spring Web.
- `target/` contains generated build output; source files and build configuration belong in Git, generated output generally does not.

### 2. Git and GitHub

- `git init -b main` initializes a local repository.
- `git status` shows working-tree and staging-area changes.
- `git add` stages changes; `git commit` records a snapshot locally.
- `git push` sends local commits to the remote repository.
- `git pull` fetches and integrates remote changes. `git pull --ff-only` refuses to create a merge commit when histories have diverged.
- `git log --oneline` displays commit history.
- `origin/main` is the local remote-tracking reference, while `main` is the local branch.
- `.gitignore` excludes matching untracked files. `git check-ignore -v HELP.md` identified the rule responsible for ignoring the generated help file.

A local commit is recoverable from the local repository; pushing provides a remote copy and enables collaboration. Local and remote histories can diverge if both are changed independently.

### 3. Spring Boot fundamentals

- `@SpringBootApplication` enables configuration, auto-configuration and component scanning.
- The Spring IoC container manages objects called beans. `ApplicationContext` is the main interface used to access this container.
- Inversion of control (IoC) delegates object lifecycle and dependency management to the framework.
- Dependency injection (DI) supplies an object's dependencies. Constructor injection is generally preferred for required dependencies; field and setter injection are alternatives.
- `@RestController` marks a controller as a Spring-managed component whose methods can write their return values to HTTP response bodies.
- `@GetMapping("/api/chess/status")` maps an HTTP GET request to the status method.
- Component scanning normally starts from the package that contains the main application class and includes its subpackages.
- `@Autowired` requests dependency injection from the container. A required dependency that cannot be resolved can cause application startup to fail.

### 4. Debugging HTTP routes

The application initially displayed a Whitelabel 404 error page. It was important to distinguish two cases:

- The server may be running successfully even when the requested URL has no matching handler.
- An incorrectly placed controller, incorrect package declaration, or mismatched request mapping can prevent the expected route from working.

The working endpoint is `GET /api/chess/status`. The root path `/` has no implemented page yet, so a 404 there is expected. After changing code, restart the server when necessary. On Windows, acknowledge the batch termination prompt after Ctrl+C.

### 5. Automated testing

| Test | What it verifies |
| --- | --- |
| Application context test | Spring can start the application context. |
| Controller unit test | Calling `status()` directly returns the expected string. |
| Controller integration test | Spring recognizes the route and returns HTTP 200 and the expected body. |

- JUnit's `@Test` marks a test method; `assertEquals(expected, actual)` compares values.
- A static import allows calling `assertEquals` without writing the class name each time.
- String assertions are case-sensitive. The exact response is `Chess engine is running!`, with lowercase "engine".
- `@SpringBootTest` loads the application context for the integration test.
- `@AutoConfigureMockMvc` configures MockMvc; `@Autowired` injects the configured object into the test.
- MockMvc performs simulated MVC HTTP requests without opening a real network port.
- Method chaining lets a request be followed by multiple expectations.

The integration test uses:

```java
mockMvc.perform(get("/api/chess/status"))
       .andExpect(status().isOk())
       .andExpect(content().string("Chess engine is running!"));
```

A direct controller test passing does not prove that Spring registered the URL correctly. The integration test checks that additional behavior.

Initial test run reported 3 tests, 0 failures, 0 errors and 0 skipped.

### 6. Chess domain modelling (evening session)

- A chess piece has a color and type. A board owns the coordinates; duplicating coordinates inside pieces can produce inconsistent state.
- A standalone enum restricts valid non-null values to named constants. Java enums can be compared with `==`. Enum references may be reassigned unless declared final, and can be null.
- Public enum names must match their filename exactly. PascalCase names (`PieceType`) and uppercase constants (`KNIGHT`) are conventions. Java is case-sensitive.
- `private` restricts field access; `protected` allows package access and eligible subclass access; `final` prevents reassignment. The Piece fields are private final and have no setters. No null validation has been implemented yet.
- Constructors have the class name, explicitly typed parameters, and no return type (not even void). `this.color = color` assigns the parameter to the field.
- Getters retrieve stored state, take no arguments here, and return the field's actual enum type, not String or void.
- Plain Java domain objects do not need Spring beans, `@SpringBootTest`, or `@Autowired`. Create them with `new`.

### 7. Piece unit testing and Git

- AAA pattern: Arrange an object, Act by invoking its getter, Assert with `assertEquals(expected, actual)`.
- Compare like types: `PieceType.BISHOP` against the returned PieceType, not the entire Piece object.
- The learner corrected nested enum declarations, constructor syntax, getter signatures, the second assertion and accidental symbol renaming in VS Code (exact cause uncertain).
- The first piece test was demonstrated, and the learner implemented the second with feedback. The learner independently staged and committed the four model/test files.
- Last reported local run: 28 December 2026, 22:07:35 IST, 5 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS in 6.096 s. Commit `cf91c3c` independently verified on GitHub main before documentation updates.

### Revision questions for the next session

1. Why can the Maven Wrapper work even if `mvn` is not installed?
2. What is the difference between staging, committing and pushing?
3. What is a bean? What does the IoC container do?
4. How does Spring discover the controller?
5. Why did the browser return 404 even though the server was running?
6. What is the difference between the unit test and the MockMvc integration test?
7. What happens if the URL or the expected response text in the integration test is wrong?
8. Can an enum variable be reassigned? How does final change that?
9. Why are coordinates stored by the board rather than the piece?
10. Why do getters have no parameters, and what should their return type be?
11. Why can PieceTest run without the Spring context? Explain Arrange, Act, Assert.

### Learning approach

Learn the fundamentals as part of building the project. First discuss the problem, reason about the design, and implement independently. Use small hints and skeletons when necessary, review mistakes, then test and commit. Full solutions are appropriate when requested or after a meaningful attempt. Keep learning notes updated after each session.

## Day 2 — 29 December 2026

### Board and object model
- `Piece[][]` stores references to Piece objects, not numbers or strings. Array elements default to null; null is an empty square. A private final array reference cannot be reassigned but its contents can change.
- Distinguish a constructor-local variable from an instance field. Getters expose controlled access rather than the raw array. getPiece returns Piece; setPiece returns void and changes the existing Board. Calling setPiece inside Board implicitly uses this; creating a new Board would modify the wrong object.
- Empty constructor plus separate initialization supports custom fixtures, saved positions and simulations. Board owns coordinates, Piece owns color/type.
- Agreed indexing: row 0 = black back rank (rank 8); row 1 = black pawns; row 6 = white pawns; row 7 = white back rank (rank 1); file a = col 0. e2 = (6,4), e4 = (4,4). Chess rank = 8-row. White moves toward decreasing row.
- Use a 1D PieceType enum array for shared back-rank order (R,N,B,Q,K,B,N,R). One loop places all 32 pieces. clearBoard removes all references before reinitialization so moved pieces cannot survive a reset.
- Enhanced for loops supply array values, not indices. Use indexed loops when column index matters; enhanced loops are useful for coordinate pairs.
- Static imports of enum constants and named starting-row constants were discussed to reduce repetition/confusion, not implemented. A Square abstraction was proposed to translate chess notation; next session will design and test it.

### Testing and debugging
- Six basic Board tests and five initialization/reset tests added. assertSame verifies identity; assertEquals expected-first compares matching types; getPiece().getType() or getColor() compares enum values. assertNull takes the actual object; assertTrue/assertFalse validate boundaries.
- Test independent expected behavior: checking each square against square (0,0) could pass a board filled with the same object. Instead assertNull on every square. Expected back-rank order is separate from the implementation. Clear test initializes first; restart test simulates c2–c4, then checks restored white pawn and empty destination.
- Read compiler errors separately from assertion failures. An unsaved Board method initially caused cannot find symbol; saving/rebuilding resolved it. Back-rank assertion expected WHITE but found BLACK (line 155); learner fixed it, then tests passed.
- Learner remembered DSA coordinate-pair arrays for boundary tests and independently applied enhanced for loops. Needs further repetition of object vs enum type, expected-first assertions, and row/rank mapping; avoid needless repetitive tasks once concept is understood.

### Git / workspace
- Flattened nested project to `C:\Users\admin\Development\chess-engine`, keeping .git, source and docs. Stale tabs recreated an identical BoardTest.java and generated .class under old path. Compared sources with git diff --no-index before removing duplicate; reset Java language server and reopened correct files. Always save/close editors before relocating projects and inspect working tree before deletion.
- Independently staged, committed and pushed basic Board (fc738ee) and initialization/reset (e5402d1); latest feature commit verified remotely. Feature code left as learner wrote it. Last learner-reported run Dec 29, 22:17:07 IST: 16 tests, zero failures/errors/skips, BUILD SUCCESS, 5.369 s.
- Next: synchronize documentation, refactor static imports/named constants, then Square tests/design. See master plan for detailed teaching handover.

### Brief revision prompts
1. Why does final on an array not make its elements immutable?
2. Why does a Board constructor create an empty board instead of a new game?
3. What does getPiece return? What does getType return?
4. Map a8, e2, h1 to row/col; which direction do white pawns move?
5. Why clear before resetting? What would fail if we forgot?
6. When do assertSame, assertEquals and assertNull differ? Why expected first?
