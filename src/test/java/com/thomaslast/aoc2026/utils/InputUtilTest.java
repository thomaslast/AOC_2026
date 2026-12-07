package com.thomaslast.aoc2026.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.thomaslast.aoc2026.exceptions.InputReadException;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Class: InputUtilTest
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Unit tests for classpath input-file loading.
 */
class InputUtilTest {

    @Test
    void shouldReadLinesFromClasspathResource() {
        List<String> lines = InputUtil.readLines("inputs/day01-example.txt");

        assertEquals(21, lines.size());
        assertEquals("57", lines.get(0));
    }

    @Test
    void shouldThrowWhenResourceIsMissing() {
        assertThrows(InputReadException.class, () -> InputUtil.readLines("inputs/does-not-exist.txt"));
    }
}
