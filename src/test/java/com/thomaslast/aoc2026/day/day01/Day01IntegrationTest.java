package com.thomaslast.aoc2026.day.day01;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.thomaslast.aoc2026.BaseIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Class: Day01IntegrationTest
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Confirms Day01 wires up correctly through a real Spring context - i.e. its
 * {@code @Autowired} service field actually gets populated by component scanning, rather than
 * relying on a null-checked assumption. Deliberately does not call runPart1()/runPart2() here:
 * those read src/main/resources/inputs/day01.txt, which is gitignored (it's your real personal
 * puzzle input) and so isn't present in a fresh clone or in CI. Behavioural coverage against the
 * puzzle's worked example lives in Day01Test and Day01DelegationTest instead, which don't depend
 * on that file.
 */
class Day01IntegrationTest extends BaseIntegrationTest {

    @Autowired
    private Day01 day01;

    @Test
    void shouldAutowireDay01ServiceThroughFullSpringContext() {
        assertNotNull(day01);
        assertNotNull(day01.day01Service);
    }
}
