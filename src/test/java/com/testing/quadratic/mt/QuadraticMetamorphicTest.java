
package com.testing.quadratic.mt;

import com.testing.quadratic.QuadraticSolver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticMetamorphicTest {

    private final QuadraticSolver solver = new QuadraticSolver();
    private static final double DELTA = 0.000001;

    // Checks whether two equations have the same roots,
    // without assuming a particular root order.
    private void assertSameRoots(
            QuadraticSolver.Result original,
            QuadraticSolver.Result transformed) {

        assertEquals(original.getType(), transformed.getType());

        double r1 = original.getRoot1Real();
        double r2 = original.getRoot2Real();

        double t1 = transformed.getRoot1Real();
        double t2 = transformed.getRoot2Real();

        boolean sameOrder =
                Math.abs(r1 - t1) < DELTA
                && Math.abs(r2 - t2) < DELTA;

        boolean reversedOrder =
                Math.abs(r1 - t2) < DELTA
                && Math.abs(r2 - t1) < DELTA;

        assertTrue(sameOrder || reversedOrder,
                "The transformed equation should preserve the roots.");
    }

    // Checks two expected roots without assuming their order.
    private void assertRootsMatch(
            double expected1,
            double expected2,
            QuadraticSolver.Result actual) {

        double actual1 = actual.getRoot1Real();
        double actual2 = actual.getRoot2Real();

        boolean sameOrder =
                Math.abs(expected1 - actual1) < DELTA
                && Math.abs(expected2 - actual2) < DELTA;

        boolean reversedOrder =
                Math.abs(expected1 - actual2) < DELTA
                && Math.abs(expected2 - actual1) < DELTA;

        assertTrue(sameOrder || reversedOrder,
                "The transformed equation should have the expected roots.");
    }

    // Relation 1: Multiplying all coefficients by a nonzero
    // constant preserves the equation's roots.
    @Test
    void testScalingCoefficientsPreservesRoots() {

        QuadraticSolver.Result original =
                solver.solve(1, -5, 6);

        QuadraticSolver.Result transformed =
                solver.solve(2, -10, 12);

        assertSameRoots(original, transformed);
    }

    // Relation 2: Shifting both roots by h transforms
    // ax^2 + bx + c into:
    // ax^2 + (b - 2ah)x + (ah^2 - bh + c).
    @Test
    void testTranslatingRoots() {

        double a = 1;
        double b = -5;
        double c = 6;
        double h = 3;

        QuadraticSolver.Result original =
                solver.solve(a, b, c);

        double transformedB = b - 2 * a * h;
        double transformedC = a * h * h - b * h + c;

        QuadraticSolver.Result transformed =
                solver.solve(a, transformedB, transformedC);

        assertEquals(original.getType(), transformed.getType());

        assertRootsMatch(
                original.getRoot1Real() + h,
                original.getRoot2Real() + h,
                transformed
        );
    }

    // Relation 3: Multiplying both roots by k transforms
    // ax^2 + bx + c into ax^2 + bkx + ck^2.
    @Test
    void testScalingRoots() {

        double a = 1;
        double b = -5;
        double c = 6;
        double k = 2;

        QuadraticSolver.Result original =
                solver.solve(a, b, c);

        QuadraticSolver.Result transformed =
                solver.solve(
                        a,
                        b * k,
                        c * k * k
                );

        assertEquals(original.getType(), transformed.getType());

        assertRootsMatch(
                original.getRoot1Real() * k,
                original.getRoot2Real() * k,
                transformed
        );
    }
}
