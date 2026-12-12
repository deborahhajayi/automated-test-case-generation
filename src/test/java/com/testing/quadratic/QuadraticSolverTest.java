package com.testing.quadratic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticSolverTest {

    private final QuadraticSolver solver = new QuadraticSolver();

    private static final double DELTA = 0.000001;

    @Test
    void testTwoDistinctRealRoots() {

        // x^2 - 5x + 6 = 0
        QuadraticSolver.Result result =
                solver.solve(1, -5, 6);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                result.getType());

        assertEquals(3.0, result.getRoot1Real(), DELTA);
        assertEquals(2.0, result.getRoot2Real(), DELTA);
    }

    @Test
    void testRepeatedRealRoot() {

        // x^2 - 4x + 4 = 0
        QuadraticSolver.Result result =
                solver.solve(1, -4, 4);

        assertEquals(
                QuadraticSolver.SolutionType.REPEATED_REAL_ROOT,
                result.getType());

        assertEquals(2.0, result.getRoot1Real(), DELTA);
        assertEquals(2.0, result.getRoot2Real(), DELTA);
    }

    @Test
    void testComplexRoots() {

        // x^2 + 2x + 5 = 0
        QuadraticSolver.Result result =
                solver.solve(1, 2, 5);

        assertEquals(
                QuadraticSolver.SolutionType.COMPLEX_ROOTS,
                result.getType());

        assertEquals(-1.0, result.getRoot1Real(), DELTA);
        assertEquals(2.0, result.getRoot1Imaginary(), DELTA);

        assertEquals(-1.0, result.getRoot2Real(), DELTA);
        assertEquals(-2.0, result.getRoot2Imaginary(), DELTA);
    }

    @Test
    void testLinearEquation() {

        // 2x + 4 = 0
        QuadraticSolver.Result result =
                solver.solve(0, 2, 4);

        assertEquals(
                QuadraticSolver.SolutionType.LINEAR,
                result.getType());

        assertEquals(-2.0, result.getRoot1Real(), DELTA);
    }

    @Test
    void testNoSolution() {

        // 0x^2 + 0x + 5 = 0
        QuadraticSolver.Result result =
                solver.solve(0, 0, 5);

        assertEquals(
                QuadraticSolver.SolutionType.NO_SOLUTION,
                result.getType());
    }

    @Test
    void testInfiniteSolutions() {

        // 0x^2 + 0x + 0 = 0
        QuadraticSolver.Result result =
                solver.solve(0, 0, 0);

        assertEquals(
                QuadraticSolver.SolutionType.INFINITE_SOLUTIONS,
                result.getType());
    }

    @Test
    void testNegativeCoefficient() {

        // -x^2 + 5x - 6 = 0
        QuadraticSolver.Result result =
                solver.solve(-1, 5, -6);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                result.getType());

        assertEquals(2.0, result.getRoot1Real(), DELTA);
        assertEquals(3.0, result.getRoot2Real(), DELTA);
    }

    @Test
    void testZeroConstant() {

        // x^2 - 3x = 0
        QuadraticSolver.Result result =
                solver.solve(1, -3, 0);

        assertEquals(
                QuadraticSolver.SolutionType.TWO_REAL_ROOTS,
                result.getType());

        assertEquals(3.0, result.getRoot1Real(), DELTA);
        assertEquals(0.0, result.getRoot2Real(), DELTA);
    }

    @Test
    void testNonFiniteCoefficientThrowsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(Double.NaN, 2, 1));

        assertThrows(
                IllegalArgumentException.class,
                () -> solver.solve(1, Double.POSITIVE_INFINITY, 1));
    }
}
