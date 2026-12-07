package com.thomaslast.aoc2026.utils;

import com.thomaslast.aoc2026.constant.Constant;
import com.thomaslast.aoc2026.exceptions.InputReadException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.apache.commons.io.IOUtils;

/**
 * Class: InputUtil
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Static helper for loading puzzle input files off the classpath
 * ({@code src/main/resources/inputs/dayNN.txt}, or {@code src/test/resources/inputs/dayNN.txt}
 * for the worked examples used in tests). Named *Util per the house convention for static
 * helper classes.
 */
public final class InputUtil {

    private InputUtil() {
        // Static utility class - no instances.
    }

    /**
     * Reads every line of the real puzzle input for the given day number, e.g. day 1 ->
     * {@code inputs/day01.txt}.
     *
     * @param dayNumber the day number (1-25)
     * @return the input file's lines, in order
     */
    public static List<String> readLinesForDay(int dayNumber) {
        String fileName = String.format(Constant.INPUT_FILE_NAME_PATTERN, dayNumber);
        return readLines(Constant.INPUT_RESOURCE_DIR + fileName);
    }

    /**
     * Reads every line of an arbitrary classpath resource.
     *
     * @param classpathPath path relative to the classpath root, e.g. "inputs/day01.txt"
     * @return the resource's lines, in order
     */
    public static List<String> readLines(String classpathPath) {
        try (InputStream inputStream = InputUtil.class.getClassLoader().getResourceAsStream(classpathPath)) {
            if (inputStream == null) {
                throw new InputReadException("Input resource not found on classpath: " + classpathPath);
            }
            return IOUtils.readLines(inputStream, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new InputReadException("Failed to read input resource: " + classpathPath, e);
        }
    }
}
