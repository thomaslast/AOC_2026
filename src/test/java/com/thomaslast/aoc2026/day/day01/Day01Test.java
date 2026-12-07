package com.thomaslast.aoc2026.day.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Class: Day01Test
 *
 * @author aoc-2026
 * @date 2026/12/07
 * @Description Tests Day 1 against the worked example from the puzzle text. TODO:
 * paste the worked example into src/test/resources/inputs/day01-example.txt, wire up
 * the real service/util classes you add for this day, and un-skip this test once Part 1 is
 * implemented - see CONVENTIONS.md for the worked-example-first approach this repo practices.
 */
class Day01Test {

    @Disabled("TODO: implement Day 1 Part 1 and fill in the worked example")
    @Test
    void shouldSolvePart1FromPuzzleExample() {
        List<String> lines = puzzleExampleLines();

        // TODO: call the real service/util for this day and assertEquals against the puzzle's
        // worked-example answer - see README.md's "Adding a new day" workflow.
        assertEquals(List.of(), lines);
    }

    private static List<String> puzzleExampleLines() {
        return InputUtil.readLines("inputs/day01-example.txt");
    }
}
