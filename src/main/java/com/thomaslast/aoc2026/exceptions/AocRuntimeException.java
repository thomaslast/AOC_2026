package com.thomaslast.aoc2026.exceptions;

/**
 * Class: AocRuntimeException
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Base unchecked exception for this project, mirroring the real codebase's habit
 * of a single project-wide base RuntimeException that more specific exceptions extend.
 */
public class AocRuntimeException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public AocRuntimeException(String message) {
        super(message);
    }

    public AocRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}
