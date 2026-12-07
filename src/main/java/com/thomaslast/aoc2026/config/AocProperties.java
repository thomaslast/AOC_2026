package com.thomaslast.aoc2026.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Class: AocProperties
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Externalised runner behaviour, bound from {@code application.yml} under the
 * {@code aoc.*} prefix. Demonstrates {@code @ConfigurationProperties} the way the real
 * codebase's config classes do. Modern Spring Boot (2.2+) would favour constructor binding with
 * {@code @ConstructorProperties}/a {@code @ConfigurationPropertiesScan} and an immutable class -
 * we use the mutable {@code @Data} + setter-binding style instead, matching the real repo.
 */
@Data
@Component
@ConfigurationProperties(prefix = "aoc")
public class AocProperties {

    /** Default "top N" used by frequency-style puzzles when a day doesn't override it. */
    private int defaultTopN = 3;

    /** Whether the runner prints per-day timing information after solving. */
    private boolean logTimings = true;
}
