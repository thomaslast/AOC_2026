# aoc-2026

My Advent of Code 2026 solutions, in Java. This repo exists as much to learn **Java** as to learn
a specific, somewhat dated dialect of enterprise Java - toolchain, layout, idioms and test style
are all deliberately modelled on that style, even where that's not what you'd pick on a green
field project today. See [CONVENTIONS.md](CONVENTIONS.md) for a guided tour of each convention
and what modern Java would do instead.

## Requirements

- JDK 11 (exactly - the build is pinned to Java 11 bytecode, see CONVENTIONS.md)
- Maven 3.9+ (only needed for the "local" path below - Docker needs nothing but Docker)

## Build & run - Docker (preferred, matches how the style this project borrows from gets built)

```sh
scripts/build.sh                 # mvn -B verify, inside maven:3.9-eclipse-temurin-11
scripts/build.sh -B package      # pass through arbitrary Maven goals/args
```

`scripts/build.sh` runs Maven inside the `maven:3.9-eclipse-temurin-11` image, mounting the repo
and your local `~/.m2` cache. If Docker (or a running Docker daemon) isn't available, it falls
back to a plain local `mvn` automatically.

## Build & run - local Maven fallback

**One-time setup:** this project uses Maven's [toolchains](https://maven.apache.org/guides/mini/guide-using-toolchains.html)
mechanism to pin the JDK used to *compile* the project to 11, independent of whatever JDK your
shell's `JAVA_HOME`/`PATH` happens to default to - so you never need to `export JAVA_HOME=...`
by hand before building. Create `~/.m2/toolchains.xml` once (not part of this repo - it's
per-machine, like Maven's `settings.xml`):

```xml
<?xml version="1.0" encoding="UTF-8"?>
<toolchains>
    <toolchain>
        <type>jdk</type>
        <provides>
            <version>11</version>
            <vendor>openjdk</vendor>
        </provides>
        <configuration>
            <jdkHome>/path/to/your/jdk-11/installation</jdkHome>
        </configuration>
    </toolchain>
</toolchains>
```

Replace `jdkHome` with wherever your JDK 11 actually lives (Homebrew on macOS: something like
`/usr/local/Cellar/openjdk@11/<version>/libexec/openjdk.jdk/Contents/Home` - run
`brew --prefix openjdk@11` to find yours). Without this file, `mvn` will fail fast with a clear
"Cannot find matching toolchain" error rather than silently compiling with the wrong JDK - which,
for this project, means Lombok 1.18.20 (pinned to match the real repo - see CONVENTIONS.md)
silently failing to generate `@Builder`/`@Slf4j`/`@Data` members on a JDK newer than it supports,
producing a wall of confusing "cannot find symbol" errors for code you never wrote by hand.

Once that's in place:

```sh
mvn -B verify
```

No `JAVA_HOME` export needed - ever, regardless of what JDK happens to be your shell's default.

## Running a day

After `mvn package` (or `scripts/build.sh package`), the build produces an executable jar at
`target/aoc-2026.jar`:

```sh
java -jar target/aoc-2026.jar       # runs every implemented day, in order
java -jar target/aoc-2026.jar 1     # runs only Day 1
java -jar target/aoc-2026.jar 1 3   # runs Day 1 and Day 3
```

Each day prints both parts' results (via SLF4J/Logback, Spring Boot's default) and how long each
part took to solve.

## Puzzle inputs

- Your **real, personal** puzzle inputs go in `src/main/resources/inputs/dayNN.txt` and are
  **gitignored** - Advent of Code asks people not to redistribute them, so they never get
  committed, even accidentally.
- The **worked examples** given in each puzzle's text (small, public, safe to share) live in
  `src/test/resources/inputs/dayNN-example.txt` and **are** committed - the tests run against
  those, not your real input.

Day 1's real input placeholder ships empty after a fresh clone; the repo still builds and tests
green without it (only the worked-example-driven tests and the Spring-wiring check run in that
case) - drop your real `day01.txt` in to also see `java -jar target/aoc-2026.jar 1` compute your
personal answer.

## Adding a new day

```sh
scripts/new-day.sh 7     # or scripts/new-day.sh 07
```

Generates, in the house style:

- `src/main/java/.../day/dayNN/DayNN.java` - a `Day` implementation stub (both parts, one class)
- `src/test/java/.../day/dayNN/DayNNTest.java` - a `@Disabled` test skeleton to fill in
- `src/main/resources/inputs/dayNN.txt` - empty, gitignored, drop your real input here
- `src/test/resources/inputs/dayNN-example.txt` - empty, committed, paste the worked example here

### Recommended workflow per day

1. **Get the example data and the expected result** from the puzzle text. Paste the example
   input into `src/test/resources/inputs/dayNN-example.txt` and note the expected answer(s).
2. **Put those into the test** - fill in `DayNNTest`'s fixture/assertions with that example and
   expected answer, remove the `@Disabled`, and implement just enough of `DayNN`
   (and any service/util it needs) to get that test green. This is the
   worked-example-first approach described in CONVENTIONS.md.
3. **Add your real puzzle input** to `src/main/resources/inputs/dayNN.txt` (gitignored, never
   committed) once the worked example passes.
4. **Run and debug against the real input**: `java -jar target/aoc-2026.jar NN` (or an
   integration test extending `BaseIntegrationTest`, if you want to debug through the full
   Spring wiring). Keep the worked-example test green throughout - it's your regression check
   while you chase down real-input edge cases.

## Project layout

```
com.thomaslast.aoc2026
├── Application.java          # entrypoint (SpringApplication, CommandLineRunner-driven)
├── runner/                   # day dispatch / CLI arg handling (Day interface, AocCommandLineRunner)
├── day/dayNN/                # DayNN.java per day - both parts in the same class
├── dto/                      # input/result carriers, Lombok @Data (incl. dto/common/LtwResult)
├── entity/                   # richer domain objects, as later puzzles warrant
├── enums/                    # enum types with a value field + static lookup
├── utils/                    # static helpers (InputUtil, ...)
├── constant/                 # Constant.java - String/int constants
├── config/                   # @Configuration / @ConfigurationProperties
└── exceptions/               # custom RuntimeExceptions + ExceptionResultHandler
```

## Day 1 status

A stub, same as every other day - generated via `scripts/new-day.sh 1`, not pre-solved. Both
parts throw `PuzzleNotImplementedException` until implemented. Part 2's statement only appears
after logging into your own AoC account and solving Part 1 anyway, so that one can't be started
until you've done Part 1 yourself and read it.
