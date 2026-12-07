package com.thomaslast.aoc2026;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Class: Application
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Entry point. Starts the Spring context (triggering {@code @Component} scanning,
 * which registers every {@code DayNN} and {@code AocCommandLineRunner}), lets Spring Boot invoke
 * the {@code CommandLineRunner}, then shuts the context down and exits with its return code so
 * the JVM doesn't hang around after a CLI invocation finishes.
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
        int exitCode = SpringApplication.exit(context, () -> 0);
        System.exit(exitCode);
    }
}
