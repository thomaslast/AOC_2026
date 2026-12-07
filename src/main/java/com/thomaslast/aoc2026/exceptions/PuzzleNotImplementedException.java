package com.thomaslast.aoc2026.exceptions;

/**
 * Class: PuzzleNotImplementedException
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Thrown by a day's solve method when that part hasn't been solved yet - e.g. Day 1
 * Part 2, which requires an authenticated AoC session to even read, so it is stubbed out rather
 * than guessed.
 */
public class PuzzleNotImplementedException extends AocRuntimeException {

    private static final long serialVersionUID = 1L;

    public PuzzleNotImplementedException(String message) {
        super(message);
    }
}
