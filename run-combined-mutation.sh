#!/bin/bash

set -euo pipefail

mkdir -p mutation-results

run_combined_mutation() {
    label=$1
    target_classes=$2
    target_tests=$3

    echo ""
    echo "========================================"
    echo "Combined PIT: $label"
    echo "========================================"

    mkdir -p "mutation-results/$label"

    mvn clean test-compile \
        org.pitest:pitest-maven:1.17.3:mutationCoverage \
        "-DtargetClasses=$target_classes" \
        "-DtargetTests=$target_tests" \
        2>&1 | tee "mutation-results/$label/run.log"

    if [ ! -d target/pit-reports ]; then
        echo "ERROR: PIT report directory not found"
        exit 1
    fi

    cp -R target/pit-reports/. "mutation-results/$label/"
}

run_combined_mutation combined-quadratic \
    "com.testing.quadratic.*" \
    "com.testing.quadratic.QuadraticSolverTest,com.testing.quadratic.ct.QuadraticCombinatorialTest,com.testing.quadratic.cpt.QuadraticCategoryPartitionTest,com.testing.quadratic.mt.QuadraticMetamorphicTest"

run_combined_mutation combined-date \
    "com.testing.dateconverter.*" \
    "com.testing.dateconverter.DateConverterTest,com.testing.dateconverter.ct.DateConverterCombinatorialTest,com.testing.dateconverter.cpt.DateConverterCategoryPartitionTest,com.testing.dateconverter.mt.DateConverterMetamorphicTest"

echo ""
echo "========================================"
echo "BOTH COMBINED PIT RUNS COMPLETED"
echo "========================================"
