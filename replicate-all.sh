#!/bin/bash

set -euo pipefail

if [ ! -f pom.xml ]; then
    echo "ERROR: Run this script from the project root."
    exit 1
fi

mkdir -p replication-results

echo ""
echo "=========================================="
echo "STARTING FULL EXPERIMENT REPLICATION"
echo "=========================================="

# ------------------------------------------------
# STEP 1: Run the complete test suite
# ------------------------------------------------

echo ""
echo "STEP 1: Running all tests and combined coverage"

mvn clean test jacoco:report \
    2>&1 | tee replication-results/full-test-and-coverage.log

# Verify total test count
python3 - <<'PY'
import xml.etree.ElementTree as ET
from pathlib import Path

reports = list(Path("target/surefire-reports").glob("TEST-*.xml"))

total = sum(
    int(ET.parse(report).getroot().attrib.get("tests", 0))
    for report in reports
)

print(f"\nTest report files: {len(reports)}")
print(f"Total tests executed: {total}")

if total != 69:
    raise SystemExit(f"ERROR: Expected 69 tests, found {total}")

print("PASS: All 69 tests were executed.")
PY

# Preserve the combined JaCoCo report before later Maven clean commands
mkdir -p replication-results/combined-jacoco
cp -R target/site/jacoco/. replication-results/combined-jacoco/

echo "Combined JaCoCo report saved."

# ------------------------------------------------
# STEP 2: Run all eight individual JaCoCo experiments
# ------------------------------------------------

echo ""
echo "STEP 2: Running individual JaCoCo experiments"

bash ./run-coverage.sh \
    2>&1 | tee replication-results/individual-coverage.log

for label in \
    baseline-quadratic baseline-date \
    ct-quadratic ct-date \
    cpt-quadratic cpt-date \
    mt-quadratic mt-date
do
    if [ ! -f "coverage-results/$label.csv" ]; then
        echo "ERROR: Missing coverage report for $label"
        exit 1
    fi
done

echo "PASS: All eight individual coverage reports exist."

# ------------------------------------------------
# STEP 3: Run all eight individual PIT experiments
# ------------------------------------------------

echo ""
echo "STEP 3: Running individual PIT experiments"

bash ./run-mutation.sh \
    2>&1 | tee replication-results/individual-mutation.log

for label in \
    baseline-quadratic baseline-date \
    ct-quadratic ct-date \
    cpt-quadratic cpt-date \
    mt-quadratic mt-date
do
    if [ ! -d "mutation-results/$label" ]; then
        echo "ERROR: Missing PIT results for $label"
        exit 1
    fi

    if ! find "mutation-results/$label" -name '*.html' | grep -q .; then
        echo "ERROR: No HTML PIT report found for $label"
        exit 1
    fi
done

echo "PASS: All eight PIT reports exist."

# ------------------------------------------------
# STEP 4: Run the timing experiment
# ------------------------------------------------

echo ""
echo "STEP 4: Running timing experiment (8 suites x 5 repetitions)"

python3 measure-times.py \
    2>&1 | tee replication-results/timing.log

# Verify timing output
python3 - <<'PY'
import csv
from pathlib import Path

raw_file = Path("timing-results/raw-times.csv")
summary_file = Path("timing-results/timing-summary.csv")

if not raw_file.exists() or not summary_file.exists():
    raise SystemExit("ERROR: Timing output files are missing.")

with raw_file.open(newline="") as f:
    raw = list(csv.DictReader(f))

with summary_file.open(newline="") as f:
    summary = list(csv.DictReader(f))

print(f"\nRaw timing measurements: {len(raw)}")
print(f"Timing summary rows: {len(summary)}")

if len(raw) != 40:
    raise SystemExit(f"ERROR: Expected 40 measurements, found {len(raw)}")

if len(summary) != 8:
    raise SystemExit(
        f"ERROR: Expected 8 timing summary rows, found {len(summary)}"
    )

print("PASS: All 40 timing measurements and 8 summaries exist.")
PY

# ------------------------------------------------
# STEP 5: Final summary
# ------------------------------------------------

echo ""
echo "=========================================="
echo "REPLICATION COMPLETED SUCCESSFULLY"
echo "=========================================="

echo ""
echo "Generated results:"
echo "- Full test and combined coverage log: replication-results/"
echo "- Combined JaCoCo report: replication-results/combined-jacoco/"
echo "- Individual JaCoCo CSV files: coverage-results/"
echo "- Individual PIT reports: mutation-results/"
echo "- Raw timing measurements: timing-results/raw-times.csv"
echo "- Timing summary: timing-results/timing-summary.csv"

echo ""
echo "All validation checks passed."
