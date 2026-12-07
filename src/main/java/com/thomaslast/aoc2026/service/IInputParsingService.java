package com.thomaslast.aoc2026.service;

import java.util.List;

/**
 * Interface: IInputParsingService
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Parses raw input file lines into typed puzzle data. Split out from the day
 * classes so days can be unit tested against already-parsed fixtures. Interface name uses the
 * "I" prefix, per the convention chosen for this project - see CONVENTIONS.md for the note on
 * the real codebase's inconsistency here (some services carry the prefix, others don't).
 */
public interface IInputParsingService {

    /**
     * Parses a list of raw lines, each containing a single integer ID, skipping blank lines.
     *
     * @param rawLines raw lines as read from the input file
     * @return the parsed IDs, in file order
     */
    List<Integer> parseIds(List<String> rawLines);
}
