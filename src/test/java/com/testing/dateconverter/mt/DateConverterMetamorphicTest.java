
package com.testing.dateconverter.mt;

import com.testing.dateconverter.DateConverter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterMetamorphicTest {

    private final DateConverter converter = new DateConverter();

    // Relation 1: Changing only the day preserves
    // the month and year in the converted output.
    @Test
    void testChangingDayPreservesMonthAndYear() {

        String firstDate = converter.convert("2026-04-10");
        String secondDate = converter.convert("2026-04-20");

        assertEquals("04/2026", firstDate.substring(3));
        assertEquals("04/2026", secondDate.substring(3));

        assertNotEquals(firstDate, secondDate);
    }

    // Relation 2: Changing only the month preserves
    // the day and year in the converted output.
    @Test
    void testChangingMonthPreservesDayAndYear() {

        String firstDate = converter.convert("2026-03-15");
        String secondDate = converter.convert("2026-04-15");

        assertEquals(
                "15/2026",
                firstDate.substring(0, 2) + firstDate.substring(5)
        );

        assertEquals(
                "15/2026",
                secondDate.substring(0, 2) + secondDate.substring(5)
        );

        assertNotEquals(firstDate, secondDate);
    }

    // Relation 3: Changing only the year preserves
    // the day and month in the converted output.
    @Test
    void testChangingYearPreservesDayAndMonth() {

        String firstDate = converter.convert("2025-06-18");
        String secondDate = converter.convert("2026-06-18");

        assertEquals("18/06", firstDate.substring(0, 5));
        assertEquals("18/06", secondDate.substring(0, 5));

        assertNotEquals(firstDate, secondDate);
    }
}
