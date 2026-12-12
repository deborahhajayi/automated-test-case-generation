
package com.testing.dateconverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public class DateConverter {

    private static final DateTimeFormatter INPUT_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd", Locale.ROOT)
                    .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter OUTPUT_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu", Locale.ROOT);

    public String convert(String date) {

        if (date == null || date.isEmpty()) {
            throw new IllegalArgumentException(
                    "Date cannot be null or empty.");
        }

        // Require the exact YYYY-MM-DD structure
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException(
                    "Date must follow YYYY-MM-DD format.");
        }

        try {
            LocalDate parsedDate =
                    LocalDate.parse(date, INPUT_FORMAT);

            return parsedDate.format(OUTPUT_FORMAT);

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid calendar date: " + date, e);
        }
    }
}
