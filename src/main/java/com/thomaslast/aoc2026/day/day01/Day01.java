package com.thomaslast.aoc2026.day.day01;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.exceptions.PuzzleNotImplementedException;
import com.thomaslast.aoc2026.runner.Day;
import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Class: Day01
 *
 * @author aoc-2026
 * @date 2026/12/07
 * @Description Advent of Code 2026, Day 1. TODO: fill in the puzzle title and solve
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
        // TODO: implement Part 1.
        throw new PuzzleNotImplementedException("Day 1 Part 1 is not implemented yet");
    }

    @Override
    public LtwResult runPart2() {
        List<String> rawLines = InputUtil.readLinesForDay(DAY_NUMBER);
        log.info("Day {} Part 2: solving with {} input lines", DAY_NUMBER, rawLines.size());
        // TODO: implement Part 2.
        throw new PuzzleNotImplementedException("Day 1 Part 2 is not implemented yet");
    }
}
