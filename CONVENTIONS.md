# CONVENTIONS.md

This repo deliberately mirrors the toolchain, layout, idioms and test style of a somewhat dated
enterprise Java codebase, even in places where that's not what current best practice would
recommend. The point is to practise *that* dialect of Java, not to write the nicest-possible
greenfield Java 11 project.

For every convention below: **what we do here**, then **what modern Java would do instead** and
why the real codebase doesn't (yet).

---

## Build & toolchain

### Maven, single module

**House style:** one `pom.xml` at the repo root, no multi-module split, no Gradle.
**Modern alternative:** Gradle's incremental builds and Kotlin DSL are nicer for larger projects,
and a multi-module split can help isolate concerns - but single-module Maven is simpler to reason
about for a project this size, and it's what the real repos use, so that's what we practise.

### `<source>11</source><target>11</target>`, not `<maven.compiler.release>`

**House style:** `maven-compiler-plugin` configured with explicit `<source>`/`<target>`.
**Modern alternative:** `<maven.compiler.release>11</maven.compiler.release>` (or the
`java.version` property some Spring Boot archetypes generate) does the same job *and* additionally
constrains the compiler to the Java 11 **API** surface, not just the bytecode version - so you
can't accidentally call a method that only exists in a newer JDK's standard library while
compiling with a newer `javac`. `source`/`target` alone only fixes the bytecode version; it's
easy to accidentally use a newer API by mistake if you build with a newer JDK. The real repos
predate widespread use of `release`, so we match the older, slightly leakier style.

### Maven Toolchains to pin the JDK itself

**House style:** `maven-toolchains-plugin` in `pom.xml`, requesting JDK 11, with a matching entry
in your own `~/.m2/toolchains.xml` (see README.md for setup). This is new to this repo, added
after hitting the exact problem it solves: without it, whichever JDK happens to be your shell's
default `JAVA_HOME` is what actually runs `javac` - and old Lombok (1.18.20, pinned to match the
real codebase) doesn't understand newer JDKs' internals, so `@Builder`/`@Slf4j`/`@Data` silently
stop generating code, producing a wall of "cannot find symbol" errors that look nothing like a
JDK-version problem.
**Modern alternative:** this one's a case where the "modern" and "house" answers are the same
thing - toolchains are the officially correct way to decouple "the JDK that launches Maven" from
"the JDK used to compile your code," and they're worth using regardless of which era of Java
style you're writing. The real codebase's build servers likely sidestep this entirely by only
ever having one JDK installed; a personal machine with several JDKs around (as this one has) is
exactly when toolchains earn their keep.


### Parent: `spring-boot-starter-parent:2.5.2`, no web starter

**House style:** keep the Boot parent (for its managed dependency versions and familiar
annotations) even though this is a CLI with no HTTP server.
**Modern alternative:** for a *real* greenfield CLI you might skip Spring entirely (plain `main`,
Picocli/JCommander for arg parsing) and save the ~2s JVM startup/context cost. We keep Spring Boot
here specifically because the point is to practise the same DI/annotation/config idioms used in
the web services at work, in a lower-stakes setting.

### Docker build via `maven:3.9-eclipse-temurin-11`

**House style:** `scripts/build.sh` runs Maven inside that image, falling back to local `mvn`.
**Modern alternative:** reproducible, hermetic builds often use a dedicated build tool (Nix,
Bazel) or at least a pinned toolchain via `.mvn/jvm.config` / `.sdkmanrc`; Docker-for-every-build
is a bit heavyweight for a solo project. It's what the real codebase does, so it's what we practise.

### No checkstyle / spotless / PMD / SonarQube / JaCoCo

**House style:** none of these plugins are configured; style is "4-space indent, ~120 col soft
limit, UTF-8", enforced by convention/review only.
**Modern alternative:** Spotless (with a formatter profile) or Checkstyle catch style drift
automatically and remove bikeshedding from code review entirely; JaCoCo gives you real coverage
numbers instead of guesses. The real repos simply don't have them configured - this is flagged
here as a gap worth filling on a team project, not a pattern worth copying.

---

## Dependencies

### Lombok for DTOs/entities, `provided` scope

**House style:** `@Data @Builder @AllArgsConstructor @NoArgsConstructor` stacked on almost every
data-carrying class.
**Modern alternative:** Java 16+ `record` types give you an immutable, `equals`/`hashCode`/
`toString` data carrier with no annotation processor and no generated-code-you-can't-see - strictly
better for simple immutable carriers like a day's puzzle-specific id/count pair. Records don't
exist on Java 11, and the real codebase predates them anyway, so Lombok stays the standard tool
for this job here.

### `commons-lang3` `StringUtils` over hand-rolled checks

**House style:** `StringUtils.isNotBlank(x)` etc., rather than
`x != null && !x.trim().isEmpty()`.
**Modern alternative:** `java.util.Optional` combined with `String::isBlank` (Java 11+) covers a
lot of the same ground with no extra dependency - `isBlank()` is actually new enough that the real
codebase, built against *older* Java 8 - 11 era code, still leans on commons-lang3 out of habit.
We use `StringUtils` here to match that habit, even though `String.isBlank()` is now available.

### `fastjson` instead of Jackson

**House style:** `com.alibaba:fastjson` for any JSON parsing, matching the real codebase.
**Modern alternative:** Jackson is the de facto standard in the Spring ecosystem (it's what
`spring-boot-starter-web`/`-json` wires up for you automatically) and has a much better security
track record - fastjson has had a number of serious deserialization CVEs over the years. If this
were a new project with no constraint to match, Jackson would be the obvious choice. We don't
currently parse any JSON (no puzzle has needed it yet), but the dependency is in place per spec,
matching the real repo's choice, for whenever one does.

### `mockito-inline` added explicitly

**House style:** declared as its own test dependency, used for static mocking - e.g. a test that
mocks `InputUtil.readLinesForDay` via `Mockito.mockStatic` to unit-test a `DayNN` class's
delegation logic without touching the filesystem.
**Modern alternative:** needing to mock static methods is often a sign the static call should be
behind an injectable interface instead - `mockito-inline` is a useful escape hatch, not something
to reach for by default. Keep one example of it somewhere because the real codebase relies on it
for exactly this kind of "static util used by a class that's otherwise hard to seam" situation.

---

## Package layout

**House style:** `com.thomaslast.aoc2026.{runner,day,dto,entity,enums,utils,constant,config,
exceptions,service}`, mirroring a typical package-by-layer-then-by-feature layout.
**Modern alternative:** package-by-feature (`day01/`, `day02/`, ... each containing its own DTOs,
services, utils) scales better for large codebases - you can see everything about one feature in
one folder, and it's much easier to delete a whole feature cleanly. Package-by-layer is what the
real codebase does, so it's what we practise; for 25 small, mostly-independent puzzles the
downside is minor anyway.

---

## Idioms

### Lombok stacking (`@Data @Builder @AllArgsConstructor @NoArgsConstructor`)

See "Lombok for DTOs" above - same record-vs-Lombok tradeoff.

### `@Accessors(chain = true)` for fluent setters

**House style:** stack it on a DTO alongside `@Builder` so builder-less call sites can still
chain setters.
**Modern alternative:** with `@Builder` already present you rarely need chained setters too -
pick one. We keep both here purely so you see the annotation and its effect in one place; real
DTOs in that house style are similarly "belt and braces".

### SLF4J placeholders (`log.info("msg: {}", arg)`), never string concatenation

**House style:** always placeholders.
**Modern alternative:** this one *is* the modern best practice already (placeholders avoid the
cost of building the message when the log level is disabled, and avoid accidental log-injection
via string concatenation) - no notes, just keep doing this.

### `XxxUtil`/`XxxUtils` static classes with private constructors

**House style:** `InputUtil` - `final` class, private no-arg constructor,
only `static` methods.
**Modern alternative:** reasonable either way; in Java 11+ you could also use a non-instantiable
`enum` with zero constants as a (slightly obscure) alternative to a private constructor, but the
private-constructor-on-a-final-class idiom is clear enough and is what the real codebase uses.

### `LtwResult` - a flat success/error wrapper, not a sealed `Result<T>`

**House style:** one class, `data`/`message`/`success`/`status` fields, static factories
`success()`/`success(data)`/`error(message)`.
**Modern alternative:** a sealed interface (`sealed interface Result<T> permits Success, Error`)
would make illegal states (e.g. `success=true` but `status=ERROR`) unrepresentable, and give you
exhaustive `switch` handling at call sites. Sealed interfaces need Java 17; on 11 (and in the real
codebase's actual era) a flat DTO with a boolean flag is the established pattern, so that's what
`LtwResult` mirrors here.

### Enums with a `value` field + static lookup, not `valueOf`

**House style:** see `ResultStatus.fromValue(String)`.
**Modern alternative:** functionally this is fine either way; it mainly exists because this house
style's enums are often backed by wire/DB values that don't match the Java constant name 1:1 (e.g.
lowercase, or a legacy numeric code), so a plain `valueOf()` wouldn't work anyway. Where the
enum's wire value *does* match its name, prefer `valueOf()` and skip the boilerplate - we keep the
lookup-method pattern here for consistency/practice even though `ResultStatus`'s values would
have worked with `valueOf()` too.

### Service `IXxxService` + `XxxServiceImpl` pairs

**House style:** one interface, one implementation, `@Service` on the impl, named `IDayNNService`
+ `DayNNServiceImpl` (or `IXxxService`/`XxxServiceImpl` for a shared helper used across days).
**Modern alternative:** if a service only ever has one implementation, the interface is pure
ceremony - Spring doesn't need it to create a proxy unless you're using JDK dynamic proxies for
AOP (CGLIB proxies, Spring's default, work fine on concrete classes). It earns its keep when you
actually have multiple implementations, or you want a clean seam for test doubles. Practise the
pair here anyway, per the brief; **note the real codebase is inconsistent about the `I` prefix
itself** - some services carry it, others are plain `XxxService` with no prefix at all. This repo
picks the `I`-prefix convention and should apply it consistently, but that's a choice made for
this repo, not a reflection of the source material.

### Field injection (old) vs constructor injection (new)

**House style:** both exist in the real codebase, and you should deliberately practise both at
least once - say, an old-style `@Autowired` package-private field on one `DayNN` class, and
Lombok's `@RequiredArgsConstructor` for constructor injection on a service it depends on.
**Modern alternative - and why constructor injection wins:** a constructor-injected `final` field
can't be left `null` by a wiring mistake (the object literally can't be constructed without it),
doesn't need reflection to set in tests (you can `new XxxServiceImpl(mockDependency)` directly -
no Spring context required), and makes circular dependencies a compile-time-visible problem
instead of a runtime one. Field injection's one practical "advantage" - a test in the same
package can poke the package-private field directly without needing a real constructor call -
isn't worth the tradeoff; constructor injection gets you equivalent testability (pass a mock to
the constructor) without needing same-package visibility tricks at all. Use constructor injection
for all new code; try the field-injected style once somewhere just so you've seen it, the way
you will in the real codebase's older files.

### `@ConfigurationProperties` with a mutable `@Data` class

**House style:** see `AocProperties` - plain setters, bound by field name.
**Modern alternative:** Spring Boot 2.2+ supports constructor binding
(`@ConstructorProperties`/`@ConfigurationPropertiesScan` + a class with no setters, often a
`record` on newer Java), which gives you properties that are immutable after startup - you can't
accidentally mutate shared config from application code. We use the mutable, setter-based style
here because it's the one the real `@ConfigurationProperties` classes use.

### Javadoc headers: `@author`/`@date`/`@Description`

**House style:** every class carries this header block (see any file in this repo).
**Modern alternative:** `@author`/`@date` tags duplicate information your VCS already tracks far
more reliably (`git log`/`git blame`), and tend to go stale (nobody updates the `@date` on a
later edit). Standard Javadoc would just describe *what* the class does and skip the
authorship/date metadata. We keep the header structure because it's instantly recognisable as
"the house style" and that familiarity is the point - but if you're ever designing Javadoc
conventions from scratch, skip the `@author`/`@date` tags.

### All comments in English

The real codebase is largely commented in Chinese; everything here is in English on purpose, so
it stays readable for this learning exercise (and for anyone else reading this repo). This is the
one convention we deliberately *don't* mirror.

---

## Tests

### Plain JUnit 5 assertions, not AssertJ

**House style:** `import static org.junit.jupiter.api.Assertions.assertEquals;` etc., even though
`spring-boot-starter-test` also brings AssertJ onto the classpath.
**Modern alternative:** AssertJ's fluent chains (`assertThat(result.getData()).isEqualTo(186276L)`)
read more like English, compose better for complex object assertions (`.extracting(...)`,
`.satisfies(...)`), and give much more readable failure messages out of the box. The real
codebase's tests were written before (or without adopting) that convention, so we match plain
JUnit `Assertions` here.

### Package-private test classes and methods

**House style:** `class DayNNTest` and `void shouldSolvePart1FromPuzzleExample()`
- no `public` modifier anywhere.
**Modern alternative:** functionally there's no difference for JUnit 5 (package-private is all it
needs) - this is a style-only convention. Dropping `public` everywhere is slightly less to type
and signals "this is only ever invoked by the test runner, never referenced from outside the
package", which is accurate.

### Behavioural, camelCase test method names

**House style:** `shouldSolvePart1FromPuzzleExample`, `shouldParseInputCorrectly` - not
`test1`/`testSolvePart1`.
**Modern alternative:** this already *is* good practice - naming tests after the behaviour they
verify (rather than the method under test) makes failures self-explanatory. `@DisplayName` can
add an even more readable sentence on top for test reports, which the real codebase doesn't use,
but could.

### Private static fixture factories at the bottom of the test class

**House style:** see `puzzleExampleLines()` in `DayNNTest` (built by `scripts/new-day.sh`).
**Modern alternative:** for more complex fixtures, a dedicated test-fixtures/builder class (or a
library like `instancio`/`easy-random`) avoids every test class growing its own slightly-different
copy of "how to build a valid X". For puzzle-input-sized fixtures like these, inline static
factories are simple enough to not need that.

### `BaseIntegrationTest` + `@SpringBootTest`, used sparingly

**House style:** one abstract base class carrying `@SpringBootTest`; extend it only for the
small number of tests that actually need real DI wiring checked. Everything else should be a
fast, context-free unit test.
**Modern alternative:** this already matches current best practice - reserve `@SpringBootTest`
(which boots a full `ApplicationContext`, costing real wall-clock time per test class) for the
small number of tests that actually need to verify wiring/integration, and keep the bulk of your
suite as plain-object unit tests that run in milliseconds.

### Worked-example-first testing

**House style:** every day's test is built from the puzzle's own worked example before the real
input is ever involved - assert against the exact example and its exact expected answer from the
puzzle text, never against the real personal input, which isn't even committed.
**Modern alternative:** this already matches good TDD/example-based-testing practice generally -
and it has a practical benefit specific to AoC: the real per-user puzzle input changes per
account, so a test can never assert against it (there's no stable "expected answer") where the
worked example's answer is public, fixed, and safe to commit.

---

## A note on Day 1

Day 1 is a stub, the same as every other day - it was deliberately stripped back down to the
`scripts/new-day.sh` template so the first real implementation in this repo is yours to write,
not a pre-solved example to copy. Its worked example is already in place at
`src/test/resources/inputs/day01-example.txt` (the real, public puzzle text's example data), so
you can start straight on step 2 of the workflow in README.md.

One real gap, not a house-style convention: Day 1 Part 2's statement is only revealed by Advent
of Code after you log in and solve Part 1 - it isn't public, unauthenticated content the way the
puzzle intro and Part 1 are. You'll need your own AoC session to read it and its worked example
once you've solved Part 1 for real.
