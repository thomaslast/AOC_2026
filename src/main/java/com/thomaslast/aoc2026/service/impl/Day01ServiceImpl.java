package com.thomaslast.aoc2026.service.impl;

import com.thomaslast.aoc2026.constant.Constant;
import com.thomaslast.aoc2026.dto.IdCountDto;
import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.exceptions.PuzzleNotImplementedException;
import com.thomaslast.aoc2026.service.IDay01Service;
import com.thomaslast.aoc2026.service.IInputParsingService;
import com.thomaslast.aoc2026.utils.FrequencyUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Class: Day01ServiceImpl
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Default {@link IDay01Service} implementation.
 *
 * Uses constructor injection via Lombok's {@code @RequiredArgsConstructor} on a {@code final}
 * field. This is the modern-style wiring used in newer files in the real codebase, and the
 * default we use for all new code here - see the field-injection example on {@code Day01} (in
 * the {@code runner.day01} package... actually {@code day.day01}) for the older style and why
 * constructor injection is preferred.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class Day01ServiceImpl implements IDay01Service {

    private final IInputParsingService inputParsingService;

    @Override
    public LtwResult solvePart1(List<String> rawLines) {
        List<Integer> ids = inputParsingService.parseIds(rawLines);
        List<IdCountDto> topIds = FrequencyUtil.topNByFrequency(ids, Constant.DAY01_TOP_N);

        long product = topIds.stream()
                .mapToLong(IdCountDto::getId)
                .reduce(1L, (a, b) -> a * b);

        log.info("Day 1 Part 1: top {} IDs {} -> product {}", Constant.DAY01_TOP_N, topIds, product);
        return LtwResult.success(product);
    }

    @Override
    public LtwResult solvePart2(List<String> rawLines) {
        // Part 2's statement and worked example are only revealed after logging into AoC and
        // solving Part 1, which this environment cannot do. Left as a clearly-marked stub rather
        // than a guessed implementation - fill this in once you've unlocked it yourself.
        throw new PuzzleNotImplementedException(
                "Day 1 Part 2 requires an authenticated AoC session to read the puzzle text; not yet implemented");
    }
}
