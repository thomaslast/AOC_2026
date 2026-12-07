package com.thomaslast.aoc2026.day.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.exceptions.PuzzleNotImplementedException;
import com.thomaslast.aoc2026.service.IDay01Service;
import com.thomaslast.aoc2026.service.impl.Day01ServiceImpl;
import com.thomaslast.aoc2026.service.impl.InputParsingServiceImpl;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Class: Day01Test
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Tests Day 1 ("Dusty Shed") against the worked example given in the puzzle text,
 * before ever touching the real input file. Wires the real service objects by hand (no Spring
 * context needed for a plain algorithm test - see Day01IntegrationTest for the wiring test).
 */
class Day01Test {

    private final IDay01Service day01Service = new Day01ServiceImpl(new InputParsingServiceImpl());

    @Test
    void shouldMultiplyThreeMostCommonIdsFromPuzzleExample() {
        LtwResult result = day01Service.solvePart1(puzzleExampleLines());

        assertEquals(true, result.isSuccess());
        assertEquals(186276L, result.getData());
    }

    @Test
    void shouldThrowForUnimplementedPart2() {
        assertThrows(PuzzleNotImplementedException.class, () -> day01Service.solvePart2(puzzleExampleLines()));
    }

    /**
     * The worked example from the Day 1 puzzle text: three most common IDs are 76, 57, 43,
     * multiplying to 186276.
     */
    private static List<String> puzzleExampleLines() {
        return Arrays.asList(
                "57", "57", "55", "57", "76", "78", "57", "45", "43",
                "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76");
    }
}
