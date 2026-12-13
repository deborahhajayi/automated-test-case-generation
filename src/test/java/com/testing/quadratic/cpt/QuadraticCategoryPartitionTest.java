
package com.testing.quadratic.cpt;

import com.testing.quadratic.QuadraticSolver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticCategoryPartitionTest {

    private final QuadraticSolver solver = new QuadraticSolver();

    /*
     * CATEGORY-PARTITION MODEL
     *
     * Characteristic 1: Leading coefficient (a)
     *   - Positive
     *   - Negative
     *   - Zero
     *
     * Characteristic 2: Linear coefficient (b)
     *   - Zero
     *   - Nonzero
     *
     * Characteristic 3: Constant coefficient (c)
     *   - Zero
     *   - Nonzero
     *
     * Characteristic 4: Discriminant (b*b - 4*a*c)
     *   - Positive
     *   - Zero
     *   - Negative
     *   Applies only when a is nonzero.
     *
     * Characteristic 5: Coefficient validity
     *   - All finite
     *   - At least one non-finite
     *
     * CONSTRAINTS
     *   - If a is zero, discriminant categories do not apply.
     *   - If a and b are zero:
     *       c = 0     -> infinitely many solutions
     *       c != 0    -> no solution
     *   - If a is zero and b is nonzero, the equation is linear.
     *   - If a is nonzero, the discriminant determines the root type.
     *   - Non-finite coefficients are tested independently as errors.
     */

    // Frame Q01: Positive a, nonzero b, nonzero c, positive discriminant.
    @Test
    void testPositiveLeadingCoefficientAndPositiveDiscriminant() {
        QuadraticSolver.Result result = solver.solve(1, -5, 6);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                result.getType()
        );
        assertTrue(
        (Math.abs(result.getRoot1Real() - 2.0) < 0.000001
                && Math.abs(result.getRoot2Real() - 3.0) < 0.000001)
        ||
        (Math.abs(result.getRoot1Real() - 3.0) < 0.000001
                && Math.abs(result.getRoot2Real() - 2.0) < 0.000001)
        );
    }

    // Frame Q02: Negative a, nonzero b, nonzero c, positive discriminant.
    @Test
    void testNegativeLeadingCoefficientAndPositiveDiscriminant() {
        QuadraticSolver.Result result = solver.solve(-1, 5, -6);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                result.getType()
        );
    }

    // Frame Q03: Positive a, nonzero b, nonzero c, zero discriminant.
    @Test
    void testZeroDiscriminant() {
        QuadraticSolver.Result result = solver.solve(1, 2, 1);

        assertEquals(
                QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                result.getType()
        );
        assertEquals(-1.0, result.getRoot1Real(), 0.000001);
    }

    // Frame Q04: Positive a, zero b, nonzero c, negative discriminant.
    @Test
    void testNegativeDiscriminant() {
        QuadraticSolver.Result result = solver.solve(1, 0, 1);

        assertEquals(
                QuadraticSolver.SolutionType.COMPLEX_ROOTS,
                result.getType()
        );
    }

    // Frame Q05: Positive a, zero b, zero c, zero discriminant.
    @Test
    void testZeroConstantAndLinearCoefficients() {
        QuadraticSolver.Result result = solver.solve(1, 0, 0);

        assertEquals(
                QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                result.getType()
        );
        assertEquals(0.0, result.getRoot1Real(), 0.000001);
    }

    // Frame Q06: Zero a, nonzero b, nonzero c.
    @Test
    void testLinearEquation() {
        QuadraticSolver.Result result = solver.solve(0, 2, 4);

        assertEquals(
                QuadraticSolver.SolutionType.LINEAR,
                result.getType()
        );
        assertEquals(-2.0, result.getRoot1Real(), 0.000001);
    }

    // Frame Q07: Zero a, zero b, zero c.
    @Test
    void testInfiniteSolutions() {
        QuadraticSolver.Result result = solver.solve(0, 0, 0);

        assertEquals(
                QuadraticSolver.SolutionType.INFINITE_SOLUTIONS,
                result.getType()
        );
    }

    // Frame Q08: Zero a, zero b, nonzero c.
    @Test
    void testNoSolution() {
        QuadraticSolver.Result result = solver.solve(0, 0, 5);

        assertEquals(
                QuadraticSolver.SolutionType.NO_SOLUTION,
                result.getType()
        );
    }

    // Frame Q09: Non-finite coefficient.
    @Test
    void testNonFiniteCoefficient() {
        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(Double.NaN, 2, 1)
        );
    }

    // Frame Q10: Infinite coefficient.
    @Test
    void testInfiniteCoefficient() {
        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(1, Double.POSITIVE_INFINITY, 2)
        );
    }

    // Frame Q11: Non-finite constant coefficient.
    @Test
    void testNonFiniteConstantCoefficient() {

        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(1, 2, Double.NaN)
        );
    }
}
