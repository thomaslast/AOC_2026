package com.thomaslast.aoc2026.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * Class: IdCountDto
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Carries a puzzle input ID together with how many times it occurred. Used by
 * {@link com.thomaslast.aoc2026.utils.FrequencyUtil} and Day 1. Modern Java would most likely make
 * this a {@code record IdCountDto(int id, long count)} - immutable, no Lombok needed - but
 * records aren't available on Java 11, so we use the Lombok-stacked DTO idiom instead.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class IdCountDto {

    private int id;
    private long count;
}
