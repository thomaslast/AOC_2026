package com.thomaslast.aoc2026.dto.common;

import com.thomaslast.aoc2026.enums.ResultStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class: LtwResult
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Unified result wrapper used as the return type of every day's solve methods,
 * modelled directly on the real codebase's {@code LtwResult}. Modern Java would likely express
 * this as a sealed {@code Result<T>}/{@code Either<Error, T>} type so success/error states can't
 * both be represented at once, but the house-style "flat DTO with a boolean flag" is what the
 * real code looks like, so that's what we practise - see CONVENTIONS.md.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtwResult {

    private Object data;
    private String message;
    private boolean success;
    private ResultStatus status;

    public static LtwResult success() {
        return LtwResult.builder()
                .success(true)
                .status(ResultStatus.OK)
                .message("OK")
                .build();
    }

    public static LtwResult success(Object data) {
        return LtwResult.builder()
                .success(true)
                .status(ResultStatus.OK)
                .message("OK")
                .data(data)
                .build();
    }

    public static LtwResult error(String message) {
        return LtwResult.builder()
                .success(false)
                .status(ResultStatus.ERROR)
                .message(message)
                .build();
    }
}
