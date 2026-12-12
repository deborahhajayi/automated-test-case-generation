package com.testing.dateconverter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterTest {

    private final DateConverter converter = new DateConverter();

    @Test
    void testStandardDateConversion() {

        assertEquals(
                "29/11/2026",
                converter.convert("2026-11-29"));
    }

    @Test
    void testBeginningOfYear() {

        assertEquals(
                "01/01/2025",
                converter.convert("2025-01-01"));
    }

    @Test
    void testEndOfYear() {

        assertEquals(
                "31/12/2025",
                converter.convert("2025-12-31"));
    }

    @Test
    void testLeapYearDate() {

        assertEquals(
                "29/02/2024",
                converter.convert("2024-02-29"));
    }

    @Test
    void testNonLeapYearFebruary29() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2025-02-29"));
    }

    @Test
    void testInvalidDay() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2025-02-30"));
    }

    @Test
    void testInvalidMonth() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2025-13-10"));
    }

    @Test
    void testInvalidDateFormat() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("29/11/2026"));
    }

    @Test
    void testMissingDate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert(""));
    }

    @Test
    void testNullDate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert(null));
    }
}
