
package com.testing.generation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class PairwiseGenerator {

    /**
     * Generates pairwise test cases for the supplied parameters.
     *
     * Each parameter contains a list of possible values.
     *
     * Example:
     * [
     *   ["Negative", "Zero", "Positive"],
     *   ["Negative", "Zero", "Positive"],
     *   ["Negative", "Zero", "Positive"]
     * ]
     */
    public static List<List<String>> generate(
            List<List<String>> parameters) {

        if (parameters == null || parameters.isEmpty()) {
            throw new IllegalArgumentException(
                    "Parameters cannot be null or empty.");
        }

        for (List<String> parameter : parameters) {
            if (parameter == null || parameter.isEmpty()) {
                throw new IllegalArgumentException(
                        "Each parameter must contain at least one value.");
            }
        }

        // Generate all possible test combinations
        List<List<String>> allCombinations = new ArrayList<>();

        generateCombinations(
                parameters,
                0,
                new ArrayList<>(),
                allCombinations
        );

        // Identify every pair that needs coverage
        Set<String> uncoveredPairs = new LinkedHashSet<>();

        for (List<String> combination : allCombinations) {
            addPairs(combination, uncoveredPairs);
        }

        List<List<String>> selectedTests = new ArrayList<>();

        // Greedily select tests that cover the most uncovered pairs
        while (!uncoveredPairs.isEmpty()) {

            List<String> bestTest = null;
            int bestCoverage = 0;

            for (List<String> candidate : allCombinations) {

                int coverage = countNewPairs(
                        candidate,
                        uncoveredPairs
                );

                if (coverage > bestCoverage) {
                    bestCoverage = coverage;
                    bestTest = candidate;
                }
            }

            if (bestTest == null || bestCoverage == 0) {
                throw new IllegalStateException(
                        "Unable to cover all parameter pairs.");
            }

            selectedTests.add(new ArrayList<>(bestTest));

            // Remove the pairs covered by the selected test
            removeCoveredPairs(bestTest, uncoveredPairs);
        }

        return selectedTests;
    }

    /**
     * Recursively generates the Cartesian product of parameter values.
     */
    private static void generateCombinations(
            List<List<String>> parameters,
            int parameterIndex,
            List<String> current,
            List<List<String>> result) {

        if (parameterIndex == parameters.size()) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (String value : parameters.get(parameterIndex)) {

            current.add(value);

            generateCombinations(
                    parameters,
                    parameterIndex + 1,
                    current,
                    result
            );

            current.remove(current.size() - 1);
        }
    }

    /**
     * Adds all pairs from a test combination to the pair set.
     */
    private static void addPairs(
            List<String> test,
            Set<String> pairs) {

        for (int i = 0; i < test.size(); i++) {

            for (int j = i + 1; j < test.size(); j++) {

                pairs.add(createPairKey(i, test.get(i),
                                        j, test.get(j)));
            }
        }
    }

    /**
     * Counts how many uncovered pairs a test would cover.
     */
    private static int countNewPairs(
            List<String> test,
            Set<String> uncoveredPairs) {

        int count = 0;

        for (int i = 0; i < test.size(); i++) {

            for (int j = i + 1; j < test.size(); j++) {

                String pair = createPairKey(
                        i, test.get(i),
                        j, test.get(j)
                );

                if (uncoveredPairs.contains(pair)) {
                    count++;
                }
            }
        }

        return count;
    }

    /**
     * Removes all pairs covered by the selected test.
     */
    private static void removeCoveredPairs(
            List<String> test,
            Set<String> uncoveredPairs) {

        for (int i = 0; i < test.size(); i++) {

            for (int j = i + 1; j < test.size(); j++) {

                String pair = createPairKey(
                        i, test.get(i),
                        j, test.get(j)
                );

                uncoveredPairs.remove(pair);
            }
        }
    }

    /**
     * Creates a unique key for a pair of parameter values.
     * Parameter indices distinguish values from different parameters.
     */
    private static String createPairKey(
            int firstIndex,
            String firstValue,
            int secondIndex,
            String secondValue) {

        return firstIndex + ":" + firstValue
                + "|" + secondIndex + ":" + secondValue;
    }
}
