
package com.testing.quadratic.cpt;

import com.testing.quadratic.QuadraticSolver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticCategoryPartitionTest {

    private final QuadraticSolver solver = new QuadraticSolver();

    @Test
    void testPositiveLeadingCoefficient() {
        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                solver.solve(1, 0, -4).getType()
        );
    }

    @Test
    void testNegativeLeadingCoefficient() {
        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                solver.solve(-1, 0, 4).getType()
        );
    }

    @Test
    void testZeroLeadingCoefficient() {
        assertEquals(
                QuadraticSolver.SolutionType.LINEAR,
                solver.solve(0, 2, 4).getType()
        );
    }

    @Test
    void testPositiveDiscriminant() {
        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                solver.solve(1, 0, -4).getType()
        );
    }

    @Test
    void testZeroDiscriminant() {
        assertEquals(
                QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                solver.solve(1, 2, 1).getType()
        );
    }

    @Test
    void testNegativeDiscriminant() {
        assertEquals(
                QuadraticSolver.SolutionType.COMPLEX_ROOTS,
                solver.solve(1, 0, 1).getType()
        );
    }

    @Test
    void testZeroBAndNonZeroC() {
        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                solver.solve(1, 0, -9).getType()
        );
    }

    @Test
    void testAllCoefficientsZero() {
        assertEquals(
                QuadraticSolver.SolutionType.INFINITE_SOLUTIONS,
                solver.solve(0, 0, 0).getType()
        );
    }

    @Test
    void testInvalidNonFiniteInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(Double.NaN, 2, 1)
        );
    }
}
