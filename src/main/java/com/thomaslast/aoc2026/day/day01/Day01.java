package com.thomaslast.aoc2026.day.day01;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.runner.Day;
import com.thomaslast.aoc2026.utils.InputUtil;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.function.Function;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Class: Day01
 *
 * @author aoc-2026
 * @date 2026/12/07
 * @Description Advent of Code 2026, Day 1.
 * both parts here - both live in this one class, per the house convention of a single DayNN
 * class per day rather than separate DayNNPart2 files.
 */
@Slf4j
@Component
public class Day01 implements Day {

    private static final int DAY_NUMBER = 1;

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
     * from. Package-private so {@code Day01Test} can call it directly with the puzzle's worked
     * example, without going through {@link InputUtil} (and its classpath resource lookup) at
     * all.
     */
    LtwResult solvePart1(List<String> rawLines) {
        // Build a map of input lines vs count and count as wqe do a for loop over each line
        Map<Integer, Long> lineCounts = countOccurrences(rawLines);
        // Take the top three values and multiply their keys
        int topThreeMultiplied = topThreeMultiplied(lineCounts, Map.Entry.<Integer, Long>comparingByValue().reversed());
        log.info("Day {} Part 1: top three multiplied is {}", DAY_NUMBER, topThreeMultiplied);
        return LtwResult.success(topThreeMultiplied);
    }

    LtwResult solvePart2(List<String> rawLines) {
        // Build a map of input lines vs count and count as wqe do a for loop over each line
        Map<Integer, Long> lineCounts = countOccurrences(rawLines);
        // Take the top three values and multiply their keys
        int topThreeMultiplied = topThreeMultiplied(lineCounts, Map.Entry.<Integer, Long>comparingByValue());
        log.info("Day {} Part 2: top three multiplied is {}", DAY_NUMBER, topThreeMultiplied);
        return LtwResult.success(topThreeMultiplied);
    }

    // pull out common code into a private function
    private Map<Integer, Long> countOccurrences(List<String> rawLines) {
        Map<Integer, Long> lineCountsLong = rawLines.stream()
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return lineCountsLong;
    }

    private int topThreeMultiplied(Map<Integer, Long> lineCounts, Comparator<Map.Entry<Integer, Long>> order) {
        List<Map.Entry<Integer, Long>> sortedEntries = lineCounts.entrySet()
                .stream()
                .sorted(order)
                .collect(Collectors.toList());
        return sortedEntries.stream().limit(3).mapToInt(Map.Entry::getKey).reduce(1, (a, b) -> a * b);
    }
}
