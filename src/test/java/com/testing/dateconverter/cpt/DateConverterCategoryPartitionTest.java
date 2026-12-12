
package com.testing.dateconverter.cpt;

import com.testing.dateconverter.DateConverter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterCategoryPartitionTest {

    private final DateConverter converter = new DateConverter();

    // Category: Valid date formats
    @Test
    void testStandardValidDate() {
        assertEquals("29/11/2026",
                converter.convert("2026-11-29"));
    }

    @Test
    void testFirstDayOfYear() {
        assertEquals("01/01/2026",
                converter.convert("2026-01-01"));
    }

    @Test
    void testLastDayOfYear() {
        assertEquals("31/12/2026",
                converter.convert("2026-12-31"));
    }

    // Category: Leap year conditions
    @Test
    void testValidLeapDay() {
        assertEquals("29/02/2024",
                converter.convert("2024-02-29"));
    }

    @Test
    void testInvalidLeapDay() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("2025-02-29"));
    }

    // Category: Month boundaries
    @Test
    void testThirtyDayMonthBoundary() {
        assertEquals("30/04/2026",
                converter.convert("2026-04-30"));
    }

    @Test
    void testThirtyOneDayMonthBoundary() {
        assertEquals("31/01/2026",
                converter.convert("2026-01-31"));
    }

    // Category: Invalid calendar dates
    @Test
    void testDayExceedsMonthLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("2026-04-31"));
    }

    @Test
    void testInvalidMonth() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("2026-13-01"));
    }

    @Test
    void testInvalidDayZero() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("2026-01-00"));
    }

    // Category: Invalid input formats
    @Test
    void testWrongDateFormat() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("29/11/2026"));
    }

    @Test
    void testMissingDate() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert(""));
    }

    @Test
    void testNullDate() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert(null));
    }
}
