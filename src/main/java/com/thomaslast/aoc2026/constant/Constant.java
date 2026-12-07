package com.thomaslast.aoc2026.constant;

/**
 * Class: Constant
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Central holder for String/int constants, mirroring the single "Constant.java"
 * file pattern used throughout the real codebase. Modern Java would favour small,
 * purpose-named constant holders (or enums) per concern instead of one grab-bag class -
 * see CONVENTIONS.md.
 */
public final class Constant {

    /** Classpath folder (under src/main/resources) that puzzle inputs are loaded from. */
    public static final String INPUT_RESOURCE_DIR = "inputs/";

    /** printf-style pattern used to build the "dayNN.txt" resource name from a day number. */
    public static final String INPUT_FILE_NAME_PATTERN = "day%02d.txt";

    /** Default number of "most common" entries Day 1 looks for (fixed by the puzzle text). */
    public static final int DAY01_TOP_N = 3;

    /** Standard charset used for all file/resource reading in this project. */
    public static final String DEFAULT_CHARSET_NAME = "UTF-8";

    private Constant() {
        // Static constant holder - no instances.
    }
}
