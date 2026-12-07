package com.thomaslast.aoc2026.exceptions;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Class: ExceptionResultHandler
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Converts any {@link Throwable} raised while solving a day into an
 * {@link LtwResult#error(String)}, logging it along the way. In a web service (like the real
 * codebase's backends) this same job would be done by a {@code @RestControllerAdvice} with
 * {@code @ExceptionHandler} methods; this CLI has no web layer, so it's a plain injectable
 * component instead, used directly by the runner.
 */
@Slf4j
@Component
public class ExceptionResultHandler {

    public LtwResult handle(int dayNumber, String partLabel, Throwable throwable) {
        log.warn("Day {} {} failed: {}", dayNumber, partLabel, throwable.getMessage());
        return LtwResult.error(throwable.getMessage());
    }
}
