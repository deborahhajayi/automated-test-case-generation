
package com.testing.dateconverter.mt;

import com.testing.dateconverter.DateConverter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterMetamorphicTest {

    private final DateConverter converter = new DateConverter();

    // Relation 1: Converting a date and converting it again
    // after reversing the formats should preserve the date.
    @Test
    void testDateConversionPreservesDateComponents() {

        String input = "2026-11-29";

        String converted = converter.convert(input);

        assertEquals("29/11/2026", converted);
    }

    // Relation 2: Changing only the day should preserve
    // the month and year in the converted output.
  @Test
  void testChangingDayPreservesMonthAndYear() {

      String firstDate = converter.convert("2026-04-10");
      String secondDate = converter.convert("2026-04-20");

      assertEquals("04/2026", firstDate.substring(3));
      assertEquals("04/2026", secondDate.substring(3));

      assertNotEquals(firstDate, secondDate);
  }

    // Relation 3: Changing only the month should preserve
    // the day and year.
    @Test
    void testChangingMonthPreservesDayAndYear() {

        String firstDate = converter.convert("2026-03-15");
        String secondDate = converter.convert("2026-04-15");

        assertEquals("15/2026",
                firstDate.substring(0, 2) + firstDate.substring(5));

        assertEquals("15/2026",
                secondDate.substring(0, 2) + secondDate.substring(5));

        assertNotEquals(firstDate, secondDate);
    }

    // Relation 4: Leap-day conversion must preserve
    // the original year, month and day.
    @Test
    void testLeapDayConversion() {

        String converted = converter.convert("2024-02-29");

        assertEquals("29/02/2024", converted);
    }

    // Relation 5: Invalid dates must remain invalid
    // when their format is otherwise correct.
    @Test
    void testInvalidDateRemainsRejected() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2025-02-29")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.convert("2026-04-31")
        );
    }
}
