package com.thomaslast.aoc2026.enums;

import java.util.Arrays;

/**
 * Class: ResultStatus
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Status codes used by {@link com.thomaslast.aoc2026.dto.common.LtwResult}. Follows the
 * house-style enum idiom: a private value field plus a static lookup method, rather than relying
 * on {@code name()}/{@code valueOf()} directly. Modern Java (16+) would likely model this as a
 * sealed hierarchy or a record-backed enum; on Java 11 we stick with the classic enum - see
 * CONVENTIONS.md.
 */
public enum ResultStatus {

    OK(200, "ok"),
    ERROR(500, "error");

    private final int code;
    private final String value;

    ResultStatus(int code, String value) {
        this.code = code;
        this.value = value;
    }

    public int getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }

    /**
     * House-style static lookup by the string value, instead of {@code ResultStatus.valueOf(...)}.
     *
     * @param value the status value to look up, e.g. "ok"
     * @return the matching enum constant
     * @throws IllegalArgumentException if no constant matches the given value
     */
    public static ResultStatus fromValue(String value) {
        return Arrays.stream(values())
                .filter(status -> status.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown ResultStatus value: " + value));
    }
}
