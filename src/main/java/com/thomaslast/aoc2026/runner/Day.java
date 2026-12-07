package com.thomaslast.aoc2026.runner;

import com.thomaslast.aoc2026.dto.common.LtwResult;

/**
 * Interface: Day
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Implemented by every {@code DayNN} class so {@link AocCommandLineRunner} can
 * discover all implemented days via Spring's collection injection (a {@code List<Day>}
 * constructor parameter gets every {@code Day} bean in the context, no manual registry needed).
 */
public interface Day {

    /**
     * @return the AoC day number this instance solves, 1-25
     */
    int getDayNumber();

    LtwResult runPart1();

    LtwResult runPart2();
}
