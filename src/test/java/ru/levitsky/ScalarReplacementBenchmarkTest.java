package ru.levitsky;

import org.junit.jupiter.api.Test;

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

        int result = b.notScalarReplacement();

        assertNotEquals(0, result);
    }
}