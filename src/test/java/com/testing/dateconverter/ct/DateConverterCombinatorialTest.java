
package com.testing.dateconverter.ct;

import com.testing.dateconverter.DateConverter;
import com.testing.generation.PairwiseGenerator;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class DateConverterCombinatorialTest {

    private final DateConverter converter = new DateConverter();

    // Parameter 1: Year type
    // Parameter 2: Month type
    // Parameter 3: Day category
    private static final List<List<String>> PARAMETERS = Arrays.asList(
            Arrays.asList("LEAP", "NON_LEAP"),
            Arrays.asList("JAN", "APR", "FEB"),
            Arrays.asList("FIRST", "LAST_VALID", "INVALID")
    );

    @TestFactory
    Stream<DynamicTest> generatePairwiseTests() {

        List<List<String>> generatedTests =
                PairwiseGenerator.generate(PARAMETERS);

        System.out.println(
                "Date Converter CT generated "
                        + generatedTests.size()
                        + " pairwise tests."
        );

        return generatedTests.stream().map(testCase ->
                DynamicTest.dynamicTest(
                        "CT date categories: " + testCase,
                        () -> verifyDate(testCase)
                )
        );
    }

    private void verifyDate(List<String> testCase) {

        String yearType = testCase.get(0);
        String monthType = testCase.get(1);
        String dayType = testCase.get(2);

        int year = yearType.equals("LEAP") ? 2024 : 2025;

        int month;
        int day;

        switch (monthType) {
            case "JAN":
                month = 1;
                break;
            case "APR":
                month = 4;
                break;
            case "FEB":
                month = 2;
                break;
            default:
                throw new IllegalArgumentException("Unknown month category");
        }

        if (dayType.equals("FIRST")) {
            day = 1;
        } else if (dayType.equals("LAST_VALID")) {

            if (month == 2) {
                day = yearType.equals("LEAP") ? 29 : 28;
            } else if (month == 4) {
                day = 30;
            } else {
                day = 31;
            }

        } else {
            // Select an invalid day for each month category.
            if (month == 2) {
                day = 30;
            } else if (month == 4) {
                day = 31;
            } else {
                day = 32;
            }
        }

        String input = String.format(
                "%04d-%02d-%02d", year, month, day
        );

        if (dayType.equals("INVALID")) {

            assertThrows(
                    IllegalArgumentException.class,
                    () -> converter.convert(input),
                    "Expected invalid date to be rejected: " + input
            );

        } else {

            String expected = String.format(
                    "%02d/%02d/%04d", day, month, year
            );

            assertEquals(expected, converter.convert(input));
        }
    }
}
