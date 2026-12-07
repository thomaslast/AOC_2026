package com.thomaslast.aoc2026.exceptions;

/**
 * Class: InputReadException
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Thrown by {@link com.thomaslast.aoc2026.utils.InputUtil} when a puzzle input resource
 * is missing from the classpath or cannot be read.
 */
public class InputReadException extends AocRuntimeException {

    private static final long serialVersionUID = 1L;

    public InputReadException(String message) {
        super(message);
    }

    public InputReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
