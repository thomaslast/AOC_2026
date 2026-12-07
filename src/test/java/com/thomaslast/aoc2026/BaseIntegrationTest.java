package com.thomaslast.aoc2026;

import org.springframework.boot.test.context.SpringBootTest;

/**
 * Class: BaseIntegrationTest
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Base class for the handful of tests that need a real Spring context (checking
 * wiring - e.g. that an {@code @Autowired} field actually gets populated - rather than algorithm
 * correctness). Most tests should stay fast, context-free plain-JUnit unit tests instead; only
 * extend this when you genuinely need the container.
 */
@SpringBootTest(classes = Application.class)
public abstract class BaseIntegrationTest {
}
