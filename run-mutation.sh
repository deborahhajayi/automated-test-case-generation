
#!/bin/bash

set -euo pipefail

mkdir -p mutation-results

run_mutation() {
    label=$1
    target_classes=$2
    target_tests=$3

    echo ""
    echo "========================================"
    echo "Running PIT: $label"
    echo "Target classes: $target_classes"
    echo "Target tests: $target_tests"
    echo "========================================"

    mkdir -p "mutation-results/$label"

    mvn clean test-compile \
        org.pitest:pitest-maven:1.17.3:mutationCoverage \
        "-DtargetClasses=$target_classes" \
        "-DtargetTests=$target_tests" \
        2>&1 | tee "mutation-results/$label/run.log"

    if [ ! -d target/pit-reports ]; then
        echo "ERROR: PIT report directory not found for $label"
        exit 1
    fi

    cp -R target/pit-reports/. "mutation-results/$label/"

    echo "Saved PIT report: mutation-results/$label/"
}

# Quadratic Solver
run_mutation baseline-quadratic \
    "com.testing.quadratic.*" \
    "com.testing.quadratic.QuadraticSolverTest"

run_mutation ct-quadratic \
    "com.testing.quadratic.*" \
    "com.testing.quadratic.ct.QuadraticCombinatorialTest"

run_mutation cpt-quadratic \
    "com.testing.quadratic.*" \
    "com.testing.quadratic.cpt.QuadraticCategoryPartitionTest"

run_mutation mt-quadratic \
    "com.testing.quadratic.*" \
    "com.testing.quadratic.mt.QuadraticMetamorphicTest"

# Date Converter
run_mutation baseline-date \
    "com.testing.dateconverter.*" \
    "com.testing.dateconverter.DateConverterTest"

run_mutation ct-date \
    "com.testing.dateconverter.*" \
    "com.testing.dateconverter.ct.DateConverterCombinatorialTest"

run_mutation cpt-date \
    "com.testing.dateconverter.*" \
    "com.testing.dateconverter.cpt.DateConverterCategoryPartitionTest"

run_mutation mt-date \
    "com.testing.dateconverter.*" \
    "com.testing.dateconverter.mt.DateConverterMetamorphicTest"

echo ""
echo "========================================"
echo "ALL EIGHT PIT RUNS COMPLETED"
echo "========================================"

find mutation-results -maxdepth 2 -type f

