package com.thomaslast.aoc2026.config;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Class: AocConfig
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description General-purpose {@code @Configuration} class. Exposes a {@link Clock} bean so
 * the runner's timing logic depends on an injectable abstraction instead of calling
 * {@code System.currentTimeMillis()} directly - makes it swappable/mockable in tests, which is
 * the point being practised here.
 */
@Configuration
public class AocConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
