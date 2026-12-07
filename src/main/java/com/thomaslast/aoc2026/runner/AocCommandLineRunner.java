package com.thomaslast.aoc2026.runner;

import com.thomaslast.aoc2026.config.AocProperties;
import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.exceptions.ExceptionResultHandler;
import java.time.Clock;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Class: AocCommandLineRunner
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Dispatches CLI arguments to the right {@link Day} implementation(s) and prints
 * timings. With no arguments, every implemented day is run in order; with one or more numeric
 * arguments, only those days are run, e.g. {@code java -jar aoc-2026.jar 1 3 7}.
 *
 * Uses constructor injection (via Lombok's {@code @RequiredArgsConstructor}): Spring
 * automatically collects every bean implementing {@link Day} into the {@code days} list, so new
 * days need no manual registration here.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AocCommandLineRunner implements CommandLineRunner {

    private final List<Day> days;
    private final AocProperties aocProperties;
    private final ExceptionResultHandler exceptionResultHandler;
    private final Clock clock;

    @Override
    public void run(String... args) {
        Map<Integer, Day> daysByNumber = days.stream()
                .collect(Collectors.toMap(Day::getDayNumber, day -> day));

        for (Integer dayNumber : resolveDayNumbers(args)) {
            Day day = daysByNumber.get(dayNumber);
            if (day == null) {
                log.warn("Day {} is not implemented yet, skipping", dayNumber);
                continue;
            }
            runPart(dayNumber, "Part 1", day::runPart1);
            runPart(dayNumber, "Part 2", day::runPart2);
        }
    }

    private List<Integer> resolveDayNumbers(String[] args) {
        if (args.length == 0) {
            return days.stream()
                    .map(Day::getDayNumber)
                    .sorted()
                    .collect(Collectors.toList());
        }
        return Arrays.stream(args)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private void runPart(int dayNumber, String partLabel, Supplier<LtwResult> action) {
        long startMillis = clock.millis();
        LtwResult result;
        try {
            result = action.get();
        } catch (Exception e) {
            result = exceptionResultHandler.handle(dayNumber, partLabel, e);
        }
        long elapsedMillis = clock.millis() - startMillis;

        if (aocProperties.isLogTimings()) {
            log.info("Day {} {}: {} ({} ms)", dayNumber, partLabel, result, elapsedMillis);
        } else {
            log.info("Day {} {}: {}", dayNumber, partLabel, result);
        }
    }
}
