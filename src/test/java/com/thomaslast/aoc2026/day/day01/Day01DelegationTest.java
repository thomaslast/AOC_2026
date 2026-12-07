package com.thomaslast.aoc2026.day.day01;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.thomaslast.aoc2026.dto.common.LtwResult;
import com.thomaslast.aoc2026.service.IDay01Service;
import com.thomaslast.aoc2026.utils.InputUtil;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * Class: Day01DelegationTest
 *
 * @author aoc-2026
 * @date 2026/12/06
 * @Description Verifies that Day01 (the thin entry point) loads its input and delegates to the
 * injected service, without exercising the real algorithm. Mocks the static
 * {@code InputUtil.readLinesForDay} via mockito-inline - plain Mockito cannot mock static
 * methods, which is exactly why mockito-inline is pulled in as an explicit test dependency.
 */
class Day01DelegationTest {

    @Test
    void shouldLoadInputAndDelegateToInjectedServiceForPart1() {
        Day01 day01 = new Day01();
        IDay01Service mockService = Mockito.mock(IDay01Service.class);
        // Package-private field, directly assignable from a test in the same package -
        // no reflection and no Spring context required.
        day01.day01Service = mockService;

        List<String> fakeLines = Collections.singletonList("42");
        LtwResult expected = LtwResult.success(1L);
        when(mockService.solvePart1(fakeLines)).thenReturn(expected);

        try (MockedStatic<InputUtil> inputUtil = mockStatic(InputUtil.class)) {
            inputUtil.when(() -> InputUtil.readLinesForDay(1)).thenReturn(fakeLines);

            LtwResult actual = day01.runPart1();

            assertSame(expected, actual);
            verify(mockService).solvePart1(fakeLines);
        }
    }
}
