
package com.testing.quadratic;

public class QuadraticSolver {

    public enum SolutionType {
        TWO_REAL_ROOTS,
        REPEATED_REAL_ROOT,
        COMPLEX_ROOTS,
        LINEAR,
        NO_SOLUTION,
        INFINITE_SOLUTIONS
    }

    public static class Result {
        private final SolutionType type;
        private final double root1Real;
        private final double root1Imaginary;
        private final double root2Real;
        private final double root2Imaginary;

        public Result(
                SolutionType type,
                double root1Real,
                double root1Imaginary,
                double root2Real,
                double root2Imaginary) {

            this.type = type;
            this.root1Real = root1Real;
            this.root1Imaginary = root1Imaginary;
            this.root2Real = root2Real;
            this.root2Imaginary = root2Imaginary;
        }

        public SolutionType getType() {
            return type;
        }

        public double getRoot1Real() {
            return root1Real;
        }

        public double getRoot1Imaginary() {
            return root1Imaginary;
        }

        public double getRoot2Real() {
            return root2Real;
        }

        public double getRoot2Imaginary() {
            return root2Imaginary;
        }
    }

    public Result solve(double a, double b, double c) {

        // Reject non-finite coefficients
        if (!Double.isFinite(a)
                || !Double.isFinite(b)
                || !Double.isFinite(c)) {
            throw new IllegalArgumentException(
                    "Coefficients must be finite numbers.");
        }

        // Case 1: a = 0, so the equation is not quadratic
        if (a == 0) {

            // Case 2: b = 0 as well
            if (b == 0) {

                // 0 = 0: infinitely many solutions
                if (c == 0) {
                    return new Result(
                            SolutionType.INFINITE_SOLUTIONS,
                            0, 0, 0, 0);
                }

                // Non-zero constant: no solution
                return new Result(
                        SolutionType.NO_SOLUTION,
                        0, 0, 0, 0);
            }

            // Linear equation: bx + c = 0
            double root = -c / b;

            return new Result(
                    SolutionType.LINEAR,
                    root, 0, root, 0);
        }

        // Calculate the discriminant
        double discriminant = b * b - 4 * a * c;

        // Case 3: two distinct real roots
        if (discriminant > 0) {

            double sqrtD = Math.sqrt(discriminant);

            double root1 = (-b + sqrtD) / (2 * a);
            double root2 = (-b - sqrtD) / (2 * a);

            return new Result(
                    SolutionType.TWO_REAL_ROOTS,
                    root1, 0, root2, 0);
        }

        // Case 4: one repeated real root
        if (discriminant == 0) {

            double root = -b / (2 * a);

            return new Result(
                    SolutionType.REPEATED_REAL_ROOT,
                    root, 0, root, 0);
        }

        // Case 5: two complex conjugate roots
        double realPart = -b / (2 * a);
        double imaginaryPart =
                Math.sqrt(-discriminant) / (2 * Math.abs(a));

        return new Result(
                SolutionType.COMPLEX_ROOTS,
                realPart, imaginaryPart,
                realPart, -imaginaryPart);
    }
}

