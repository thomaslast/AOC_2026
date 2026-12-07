package com.thomaslast.aoc2026.day.day01;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.runner.Day;
import com.thomaslast.aoc2026.service.IDay01Service;
import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Class: Day01
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Advent of Code 2026, Day 1: "Dusty Shed". Both parts live in this one class, per
 * the house convention of a single {@code DayNN} class per day rather than separate
 * {@code DayNNPart2} files.
 */
@Slf4j
@Component
public class Day01 implements Day {

    private static final int DAY_NUMBER = 1;

    /*
     * Field injection with @Autowired on a package-private field - this is the predominant style
     * in the older parts of the real codebase, reproduced here deliberately as the "old style"
     * example. Prefer constructor injection instead (see Day01ServiceImpl): it allows the field
     * to be final, makes the dependency explicit and required in the constructor signature,
     * lets the class be constructed without reflection/a Spring context in plain unit tests, and
     * fails fast at construction time instead of leaving a silently-null field when wiring is
     * misconfigured.
     */
    @Autowired
    IDay01Service day01Service;

    @Override
    public int getDayNumber() {
        return DAY_NUMBER;
    }

    @Override
    public LtwResult runPart1() {
        List<String> rawLines = InputUtil.readLinesForDay(DAY_NUMBER);
        log.info("Day {} Part 1: solving with {} input lines", DAY_NUMBER, rawLines.size());
        return day01Service.solvePart1(rawLines);
    }

    @Override
    public LtwResult runPart2() {
        List<String> rawLines = InputUtil.readLinesForDay(DAY_NUMBER);
        log.info("Day {} Part 2: solving with {} input lines", DAY_NUMBER, rawLines.size());
        return day01Service.solvePart2(rawLines);
    }
}
