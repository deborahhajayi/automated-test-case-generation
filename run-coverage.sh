
#!/bin/bash

set -euo pipefail

mkdir -p coverage-results
mkdir -p jacoco-results
mkdir -p jacoco-exec

run_coverage() {
    label=$1
    test_class=$2

    echo ""
    echo "========================================"
    echo "Running $label"
    echo "Test class: $test_class"
    echo "========================================"

    exec_file="target/${label}.exec"
    report_dir="jacoco-results/${label}"

    mvn clean test jacoco:report \
        "-Dtest=$test_class" \
        "-Djacoco.destFile=$exec_file" \
        "-Djacoco.dataFile=$exec_file"

    # Preserve execution data.
    cp "$exec_file" "jacoco-exec/${label}.exec"

    # Preserve the complete generated report.
    mkdir -p "$report_dir"
    cp -R target/site/jacoco/. "$report_dir/"

    echo "Saved:"
    echo "  CSV:  $report_dir/jacoco.csv"
    echo "  HTML: $report_dir/index.html"
    echo "  XML:  $report_dir/jacoco.xml"
    echo "  EXEC: jacoco-exec/${label}.exec"
}

run_coverage baseline-quadratic \
    com.testing.quadratic.QuadraticSolverTest

run_coverage baseline-date \
    com.testing.dateconverter.DateConverterTest

run_coverage ct-quadratic \
    com.testing.quadratic.ct.QuadraticCombinatorialTest

run_coverage ct-date \
    com.testing.dateconverter.ct.DateConverterCombinatorialTest

run_coverage cpt-quadratic \
    com.testing.quadratic.cpt.QuadraticCategoryPartitionTest

run_coverage cpt-date \
    com.testing.dateconverter.cpt.DateConverterCategoryPartitionTest

run_coverage mt-quadratic \
    com.testing.quadratic.mt.QuadraticMetamorphicTest

run_coverage mt-date \
    com.testing.dateconverter.mt.DateConverterMetamorphicTest

echo ""
echo "========================================"
echo "ALL EIGHT COVERAGE RUNS COMPLETED"
echo "========================================"

echo "Execution data:"
ls -lh jacoco-exec/

echo "Coverage reports:"
find jacoco-results -name "jacoco.csv" -o -name "jacoco.xml"
