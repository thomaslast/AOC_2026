#!/usr/bin/env bash
#
# Stamps out the boilerplate for a new Advent of Code day: the DayNN class, its test, and the
# input resource placeholders - in the same style as Day 1.
#
# Usage: scripts/new-day.sh 7      (or scripts/new-day.sh 07)
#
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")/.."

if [ $# -ne 1 ]; then
    echo "usage: $0 <day-number 1-25>" >&2
    exit 1
fi

RAW_DAY="$1"
# Strip any leading zero before validating/formatting, so both "7" and "07" work.
DAY_NUM=$((10#$RAW_DAY))

if [ "$DAY_NUM" -lt 1 ] || [ "$DAY_NUM" -gt 25 ]; then
    echo "error: day number must be between 1 and 25, got '$RAW_DAY'" >&2
    exit 1
fi

DAY_PADDED=$(printf "%02d" "$DAY_NUM")
PACKAGE_DIR="day${DAY_PADDED}"
CLASS_NAME="Day${DAY_PADDED}"
# e.g. "Day07" -> "day07", for the local variable name in the generated test.
INSTANCE_VAR=$(echo "$CLASS_NAME" | tr '[:upper:]' '[:lower:]')

MAIN_DIR="src/main/java/com/thomaslast/aoc2026/day/${PACKAGE_DIR}"
TEST_DIR="src/test/java/com/thomaslast/aoc2026/day/${PACKAGE_DIR}"
MAIN_CLASS_FILE="${MAIN_DIR}/${CLASS_NAME}.java"
TEST_CLASS_FILE="${TEST_DIR}/${CLASS_NAME}Test.java"
MAIN_INPUT_FILE="src/main/resources/inputs/day${DAY_PADDED}.txt"
TEST_INPUT_FILE="src/test/resources/inputs/day${DAY_PADDED}-example.txt"

if [ -e "$MAIN_CLASS_FILE" ]; then
    echo "error: $MAIN_CLASS_FILE already exists, aborting" >&2
    exit 1
fi

mkdir -p "$MAIN_DIR" "$TEST_DIR" "$(dirname "$MAIN_INPUT_FILE")" "$(dirname "$TEST_INPUT_FILE")"

cat > "$MAIN_CLASS_FILE" <<JAVA
package com.thomaslast.aoc2026.day.${PACKAGE_DIR};

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.exceptions.PuzzleNotImplementedException;
import com.thomaslast.aoc2026.runner.Day;
import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Class: ${CLASS_NAME}
 *
 * @author aoc-2026
 * @date $(date +%Y/%m/%d)
 * @Description Advent of Code 2026, Day ${DAY_NUM}. TODO: fill in the puzzle title and solve
 * both parts here - both live in this one class, per the house convention of a single DayNN
 * class per day rather than separate DayNNPart2 files.
 */
@Slf4j
@Component
public class ${CLASS_NAME} implements Day {

    private static final int DAY_NUMBER = ${DAY_NUM};

    @Override
    public int getDayNumber() {
        return DAY_NUMBER;
    }

    @Override
    public LtwResult runPart1() {
        List<String> rawLines = InputUtil.readLinesForDay(DAY_NUMBER);
        log.info("Day {} Part 1: solving with {} input lines", DAY_NUMBER, rawLines.size());
        return solvePart1(rawLines);
    }

    @Override
    public LtwResult runPart2() {
        List<String> rawLines = InputUtil.readLinesForDay(DAY_NUMBER);
        log.info("Day {} Part 2: solving with {} input lines", DAY_NUMBER, rawLines.size());
        return solvePart2(rawLines);
    }

    /**
     * Solves Part 1 given already-loaded input lines, independent of where those lines came
     * from. Package-private so {@code ${CLASS_NAME}Test} can call it directly with the puzzle's
     * worked example, without going through {@link InputUtil} (and its classpath resource
     * lookup) at all.
     */
    LtwResult solvePart1(List<String> rawLines) {
        // TODO: implement Part 1.
        throw new PuzzleNotImplementedException("Day ${DAY_NUM} Part 1 is not implemented yet");
    }

    /**
     * Solves Part 2 given already-loaded input lines - see {@link #solvePart1(List)}.
     */
    LtwResult solvePart2(List<String> rawLines) {
        // TODO: implement Part 2.
        throw new PuzzleNotImplementedException("Day ${DAY_NUM} Part 2 is not implemented yet");
    }
}
JAVA

cat > "$TEST_CLASS_FILE" <<JAVA
package com.thomaslast.aoc2026.day.${PACKAGE_DIR};

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Class: ${CLASS_NAME}Test
 *
 * @author aoc-2026
 * @date $(date +%Y/%m/%d)
 * @Description Tests Day ${DAY_NUM} against the worked example from the puzzle text. TODO:
 * paste the worked example into src/test/resources/inputs/day${DAY_PADDED}-example.txt, fill in
 * the puzzle's expected answer below, and un-skip each test once that part is implemented. Calls
 * solvePart1/solvePart2 directly (not runPart1/runPart2 - those load the real input file instead
 * of the example) - see CONVENTIONS.md for the worked-example-first approach this repo practices.
 */
class ${CLASS_NAME}Test {

    @Disabled("TODO: implement Day ${DAY_NUM} Part 1 and fill in the puzzle's expected answer")
    @Test
    void shouldSolvePart1FromPuzzleExample() {
        List<String> lines = puzzleExampleLines();
        ${CLASS_NAME} ${INSTANCE_VAR} = new ${CLASS_NAME}();

        // TODO: replace 0 with the puzzle's expected answer for the worked example.
        assertEquals(0, ${INSTANCE_VAR}.solvePart1(lines).getData());
    }

    @Disabled("TODO: implement Day ${DAY_NUM} Part 2 and fill in the puzzle's expected answer")
    @Test
    void shouldSolvePart2FromPuzzleExample() {
        List<String> lines = puzzleExampleLines();
        ${CLASS_NAME} ${INSTANCE_VAR} = new ${CLASS_NAME}();

        // TODO: replace 0 with the puzzle's expected answer for the worked example.
        assertEquals(0, ${INSTANCE_VAR}.solvePart2(lines).getData());
    }

    private static List<String> puzzleExampleLines() {
        return InputUtil.readLines("inputs/day${DAY_PADDED}-example.txt");
    }
}
JAVA

touch "$MAIN_INPUT_FILE"
cat > "$TEST_INPUT_FILE" <<'TXT'
TODO: paste the worked example input from the puzzle text here.
TXT

echo "Created:"
echo "  $MAIN_CLASS_FILE"
echo "  $TEST_CLASS_FILE"
echo "  $MAIN_INPUT_FILE (gitignored - drop your real input here)"
echo "  $TEST_INPUT_FILE (commit this one, with the puzzle's worked example)"
