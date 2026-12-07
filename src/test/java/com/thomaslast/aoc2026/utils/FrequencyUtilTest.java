package com.thomaslast.aoc2026.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.thomaslast.aoc2026.dto.IdCountDto;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Class: FrequencyUtilTest
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Unit tests for the frequency-counting helper behind Day 1.
 */
class FrequencyUtilTest {

    @Test
    void shouldReturnTopNValuesOrderedByFrequencyDescending() {
        List<IdCountDto> result = FrequencyUtil.topNByFrequency(puzzleExampleValues(), 3);

        assertEquals(3, result.size());
        assertEquals(57, result.get(0).getId());
        assertEquals(6L, result.get(0).getCount());
        assertEquals(43, result.get(1).getId());
        assertEquals(5L, result.get(1).getCount());
        assertEquals(76, result.get(2).getId());
        assertEquals(4L, result.get(2).getCount());
    }

    @Test
    void shouldReturnFewerThanTopNWhenNotEnoughDistinctValuesExist() {
        List<IdCountDto> result = FrequencyUtil.topNByFrequency(Arrays.asList(1, 1, 2), 5);

        assertEquals(2, result.size());
    }

    private static List<Integer> puzzleExampleValues() {
        return Arrays.asList(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76);
    }
}
