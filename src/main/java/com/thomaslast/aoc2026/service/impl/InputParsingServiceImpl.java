package com.thomaslast.aoc2026.service.impl;

import com.thomaslast.aoc2026.service.IInputParsingService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * Class: InputParsingServiceImpl
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Default {@link IInputParsingService} implementation shared by the day classes.
 */
@Slf4j
@Service
public class InputParsingServiceImpl implements IInputParsingService {

    @Override
    public List<Integer> parseIds(List<String> rawLines) {
        List<Integer> ids = rawLines.stream()
                // StringUtils.isNotBlank instead of a hand-rolled null/empty/whitespace check.
                .filter(StringUtils::isNotBlank)
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        log.info("Parsed {} IDs from {} raw lines", ids.size(), rawLines.size());
        return ids;
    }
}
