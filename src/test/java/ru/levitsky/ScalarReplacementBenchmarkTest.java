package ru.levitsky;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ScalarReplacementBenchmarkTest {

    @Test
    void scalarReplacementShouldReturnExpectedValue() {
        ScalarReplacementBenchmark b = new ScalarReplacementBenchmark();

        assertEquals(52, b.scalarReplacement());
    }

    @Test
    void notScalarReplacementShouldReturnIdentityHash() {
        ScalarReplacementBenchmark b = new ScalarReplacementBenchmark();

        int result = b.allocationWithoutEscape();

        assertNotEquals(0, result);
    }

    @Test
    void escapeShouldReturnPoint() {
        ScalarReplacementBenchmark b = new ScalarReplacementBenchmark();

        var point = b.allocationWithEscape();

        assertAll(
                () -> assertEquals(42, point.x),
                () -> assertEquals(10, point.y)
        );
    }
}