package com.thomaslast.aoc2026.utils;

import com.thomaslast.aoc2026.dto.IdCountDto;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Class: FrequencyUtil
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Static helper for counting occurrences of values and picking the N most common
 * ones - the core of Day 1 Part 1. Named *Util per the house convention for static helper
 * classes.
 */
public final class FrequencyUtil {

    private FrequencyUtil() {
        // Static utility class - no instances.
    }

    /**
     * Counts occurrences of each value and returns the {@code topN} most frequent ones, in
     * descending order of frequency. Ties are broken by first-seen order in {@code values},
     * since the grouping uses an insertion-ordered map and {@link java.util.stream.Stream#sorted}
     * is a stable sort.
     *
     * @param values the values to count, e.g. parsed puzzle IDs
     * @param topN   how many of the most frequent values to return
     * @return up to {@code topN} {@link IdCountDto} entries, most frequent first
     */
    public static List<IdCountDto> topNByFrequency(List<Integer> values, int topN) {
        Map<Integer, Long> counts = values.stream()
                .collect(Collectors.groupingBy(value -> value, LinkedHashMap::new, Collectors.counting()));

        return counts.entrySet().stream()
                .sorted(Comparator.<Map.Entry<Integer, Long>>comparingLong(Map.Entry::getValue).reversed())
                .limit(topN)
                .map(entry -> IdCountDto.builder().id(entry.getKey()).count(entry.getValue()).build())
                .collect(Collectors.toList());
    }
}
