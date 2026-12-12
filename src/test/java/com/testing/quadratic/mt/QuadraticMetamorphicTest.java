
package com.testing.quadratic.mt;

import com.testing.quadratic.QuadraticSolver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadraticMetamorphicTest {

    private final QuadraticSolver solver = new QuadraticSolver();
    private static final double DELTA = 0.000001;

    // Compare roots without assuming a particular order.
    private void assertSameRoots(
            QuadraticSolver.Result original,
            QuadraticSolver.Result transformed) {

        assertEquals(original.getType(), transformed.getType());

        double originalRoot1 = original.getRoot1Real();
        double originalRoot2 = original.getRoot2Real();

        double transformedRoot1 = transformed.getRoot1Real();
        double transformedRoot2 = transformed.getRoot2Real();

        boolean sameOrder =
                Math.abs(originalRoot1 - transformedRoot1) < DELTA
                && Math.abs(originalRoot2 - transformedRoot2) < DELTA;

        boolean reversedOrder =
                Math.abs(originalRoot1 - transformedRoot2) < DELTA
                && Math.abs(originalRoot2 - transformedRoot1) < DELTA;

        assertTrue(sameOrder || reversedOrder,
                "The transformed equation should have the same roots.");
    }

    // Relation 1: Scaling coefficients preserves roots.
    @Test
    void testScalingCoefficientsPreservesRoots() {

        QuadraticSolver.Result original =
                solver.solve(1, -5, 6);

        QuadraticSolver.Result scaled =
                solver.solve(2, -10, 12);

        assertSameRoots(original, scaled);
    }

    // Relation 2: Negating coefficients preserves roots.
    @Test
    void testNegatingCoefficientsPreservesRoots() {

        QuadraticSolver.Result original =
                solver.solve(1, -5, 6);

        QuadraticSolver.Result negated =
                solver.solve(-1, 5, -6);

        assertSameRoots(original, negated);
    }

    // Relation 3: Sum of roots equals -b/a.
    @Test
    void testSumOfRootsRelation() {

        double a = 1;
        double b = -5;
        double c = 6;

        QuadraticSolver.Result result = solver.solve(a, b, c);

        double rootSum =
                result.getRoot1Real() + result.getRoot2Real();

        assertEquals(-b / a, rootSum, DELTA);
    }

    // Relation 4: Product of roots equals c/a.
    @Test
    void testProductOfRootsRelation() {

        double a = 1;
        double b = -5;
        double c = 6;

        QuadraticSolver.Result result = solver.solve(a, b, c);

        double rootProduct =
                result.getRoot1Real() * result.getRoot2Real();

        assertEquals(c / a, rootProduct, DELTA);
    }
}
