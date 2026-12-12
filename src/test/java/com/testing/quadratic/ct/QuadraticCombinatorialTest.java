
package com.testing.quadratic.ct;

import com.testing.generation.PairwiseGenerator;
import com.testing.quadratic.QuadraticSolver;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticCombinatorialTest {

    private final QuadraticSolver solver = new QuadraticSolver();

    private static final double DELTA = 0.000001;

    // Three representative values for each coefficient
    private static final List<List<String>> PARAMETERS =
            Arrays.asList(
                    Arrays.asList("-1", "0", "1"),
                    Arrays.asList("-1", "0", "1"),
                    Arrays.asList("-1", "0", "1")
            );

    /**
     * Generate and execute pairwise combinations.
     */
    @TestFactory
    Stream<DynamicTest> generatePairwiseTests() {

        List<List<String>> generatedTests =
                PairwiseGenerator.generate(PARAMETERS);

        System.out.println(
                "Quadratic CT generated "
                        + generatedTests.size() + " pairwise tests.");

        return generatedTests.stream()
                .map(testCase -> DynamicTest.dynamicTest(
                        "CT coefficients: " + testCase,
                        () -> verifyQuadraticResult(testCase)
                ));
    }

    /**
     * Verify each generated coefficient combination.
     */
    private void verifyQuadraticResult(List<String> testCase) {

        double a = Double.parseDouble(testCase.get(0));
        double b = Double.parseDouble(testCase.get(1));
        double c = Double.parseDouble(testCase.get(2));

        QuadraticSolver.Result result = solver.solve(a, b, c);

        if (a == 0) {

            if (b == 0) {

                if (c == 0) {
                    assertEquals(
                            QuadraticSolver.SolutionType.INFINITE_SOLUTIONS,
                            result.getType());
                } else {
                    assertEquals(
                            QuadraticSolver.SolutionType.NO_SOLUTION,
                            result.getType());
                }

            } else {
                assertEquals(
                        QuadraticSolver.SolutionType.LINEAR,
                        result.getType());

                double root = result.getRoot1Real();

                assertEquals(
                        0.0,
                        b * root + c,
                        DELTA);
            }

            return;
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant > 0) {

            assertEquals(
                    QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                    result.getType());

            assertEquals(
                    0.0,
                    a * Math.pow(result.getRoot1Real(), 2)
                            + b * result.getRoot1Real() + c,
                    DELTA);

            assertEquals(
                    0.0,
                    a * Math.pow(result.getRoot2Real(), 2)
                            + b * result.getRoot2Real() + c,
                    DELTA);

        } else if (discriminant == 0) {

            assertEquals(
                    QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                    result.getType());

            double root = result.getRoot1Real();

            assertEquals(
                    0.0,
                    a * root * root + b * root + c,
                    DELTA);

        } else {

            assertEquals(
                    QuadraticSolver.SolutionType.COMPLEX_ROOTS,
                    result.getType());

            assertEquals(
                    result.getRoot1Real(),
                    result.getRoot2Real(),
                    DELTA);

            assertEquals(
                    result.getRoot1Imaginary(),
                    -result.getRoot2Imaginary(),
                    DELTA);

            assertTrue(result.getRoot1Imaginary() > 0);
        }
    }

    /**
     * Additional boundary tests for discriminant behaviour.
     * These supplement the generated pairwise combinations.
     */
    @Test
    void testDiscriminantBoundaries() {

        // Discriminant = 0: repeated root
        QuadraticSolver.Result repeated =
                solver.solve(1, 2, 1);

        assertEquals(
                QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                repeated.getType());

        // Discriminant < 0: complex roots
        QuadraticSolver.Result complex =
                solver.solve(1, 0, 1);

        assertEquals(
                QuadraticSolver.SolutionType.COMPLEX_ROOTS,
                complex.getType());

        // Discriminant > 0: two distinct real roots
        QuadraticSolver.Result real =
                solver.solve(1, 3, 1);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                real.getType());
    }
}
