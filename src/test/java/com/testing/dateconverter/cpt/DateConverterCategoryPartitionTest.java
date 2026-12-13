
package com.testing.dateconverter.cpt;

import com.testing.dateconverter.DateConverter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterCategoryPartitionTest {

    private final DateConverter converter = new DateConverter();

    /*
     * CATEGORY-PARTITION MODEL
     *
     * Characteristic 1: Input presence
     *   - Null
     *   - Empty
     *   - Non-empty
     *
     * Characteristic 2: Input format
     *   - Correct format (uuuu-MM-dd)
     *   - Incorrect format
     *
     * Characteristic 3: Year
     *   - Leap year
     *   - Non-leap year
     *
     * Characteristic 4: Month
     *   - 31-day month
     *   - 30-day month
     *   - February
     *   - Invalid month
     *
     * Characteristic 5: Day
     *   - First day
     *   - Last valid day
     *   - Zero
     *   - Exceeds month limit
     *
     * CONSTRAINTS
     *   - Null and empty inputs are tested independently.
     *   - Incorrect formats are tested independently.
     *   - Calendar characteristics apply only to correctly formatted dates.
     *   - February's last valid day depends on leap-year status.
     *   - A 30-day month has day 30 as its last valid day.
     *   - A 31-day month has day 31 as its last valid day.
     *   - Invalid calendar dates must be rejected.
     */

    // Frame D01: Standard valid date.
    @Test
    void testStandardValidDate() {
        assertEquals(
                "29/11/2026",
                converter.convert("2026-11-29")
        );
    }

    // Frame D02: First day of a 31-day month.
    @Test
    void testFirstDayOf31DayMonth() {
        assertEquals(
                "01/01/2026",
                converter.convert("2026-01-01")
        );
    }

    // Frame D03: Last valid day of a 31-day month.
    @Test
    void testLastDayOf31DayMonth() {
        assertEquals(
                "31/01/2026",
                converter.convert("2026-01-31")
        );
    }

    // Frame D04: Last valid day of a 30-day month.
    @Test
    void testLastDayOf30DayMonth() {
        assertEquals(
                "30/04/2026",
                converter.convert("2026-04-30")
        );
    }

    // Frame D05: Last valid day of February in a leap year.
    @Test
    void testLastDayOfFebruaryInLeapYear() {
        assertEquals(
                "29/02/2024",
                converter.convert("2024-02-29")
        );
    }

    // Frame D06: Last valid day of February in a non-leap year.
    @Test
    void testLastDayOfFebruaryInNonLeapYear() {
        assertEquals(
                "28/02/2025",
                converter.convert("2025-02-28")
        );
    }

    // Frame D07: Invalid leap day in a non-leap year.
    @Test
    void testInvalidLeapDay() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2025-02-29")
        );
    }

    // Frame D08: Day exceeds a 30-day month's limit.
    @Test
    void testDayExceeds30DayMonthLimit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2026-04-31")
        );
    }

    // Frame D09: Day zero.
    @Test
    void testDayZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2026-01-00")
        );
    }

    // Frame D10: Invalid month.
    @Test
    void testInvalidMonth() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2026-13-01")
        );
    }

    // Frame D11: Incorrect input format.
    @Test
    void testIncorrectFormat() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("29/11/2026")
        );
    }

    // Frame D12: Empty input [Error].
    @Test
    void testEmptyInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("")
        );
    }

    // Frame D13: Null input [Error].
    @Test
    void testNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert(null)
        );
    }
}
