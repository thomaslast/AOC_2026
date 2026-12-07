package com.thomaslast.aoc2026.service;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import java.util.List;

/**
 * Interface: IDay01Service
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Business logic for Advent of Code 2026 Day 1, "Dusty Shed". Kept separate from
 * the {@code Day01} class itself so the day class stays a thin entry point and the algorithm is
 * independently testable/mockable - this is the "service interface + impl pair" pattern used
 * throughout the real codebase.
 */
public interface IDay01Service {

    /**
     * Part 1: find the three IDs that occur most often in the list and multiply them together.
     *
     * @param rawLines raw input lines, one ID per line
     * @return a success {@link LtwResult} wrapping the product as a {@code Long}
     */
    LtwResult solvePart1(List<String> rawLines);

    /**
     * Part 2: not solvable from public data - see CONVENTIONS.md / README for why.
     *
     * @param rawLines raw input lines
     * @return never returns normally; always throws
     */
    LtwResult solvePart2(List<String> rawLines);
}
