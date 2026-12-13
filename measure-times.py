import csv
import statistics
import subprocess
import xml.etree.ElementTree as ET
from pathlib import Path

REPEATS = 5

SUITES = [
    ("Quadratic", "Baseline",
     "com.testing.quadratic.QuadraticSolverTest"),
    ("Quadratic", "CT",
     "com.testing.quadratic.ct.QuadraticCombinatorialTest"),
    ("Quadratic", "CPT",
     "com.testing.quadratic.cpt.QuadraticCategoryPartitionTest"),
    ("Quadratic", "MT",
     "com.testing.quadratic.mt.QuadraticMetamorphicTest"),

    ("Date", "Baseline",
     "com.testing.dateconverter.DateConverterTest"),
    ("Date", "CT",
     "com.testing.dateconverter.ct.DateConverterCombinatorialTest"),
    ("Date", "CPT",
     "com.testing.dateconverter.cpt.DateConverterCategoryPartitionTest"),
    ("Date", "MT",
     "com.testing.dateconverter.mt.DateConverterMetamorphicTest"),
]

REPORT_DIR = Path("target/surefire-reports")
RESULT_DIR = Path("timing-results")
RESULT_DIR.mkdir(exist_ok=True)

raw_results = []

for repetition in range(1, REPEATS + 1):
    print(f"\n========== TIMING RUN {repetition}/{REPEATS} ==========")

    for program, approach, test_class in SUITES:
        print(f"\nRunning {program} {approach}...")

        subprocess.run(
            ["mvn", "-q", "test", f"-Dtest={test_class}"],
            check=True
        )

        report_file = REPORT_DIR / f"TEST-{test_class}.xml"

        if not report_file.exists():
            raise FileNotFoundError(
                f"Surefire report not found: {report_file}"
            )

        root = ET.parse(report_file).getroot()
        elapsed = float(root.attrib["time"])

        raw_results.append({
            "run": repetition,
            "program": program,
            "approach": approach,
            "test_class": test_class,
            "execution_time_seconds": elapsed
        })

        print(f"Completed in {elapsed:.6f} seconds")

# Save individual measurements
with open(RESULT_DIR / "raw-times.csv", "w", newline="") as f:
    writer = csv.DictWriter(f, fieldnames=raw_results[0].keys())
    writer.writeheader()
    writer.writerows(raw_results)

# Calculate mean and population standard deviation
summary = []

for program, approach, test_class in SUITES:
    values = [
        row["execution_time_seconds"]
        for row in raw_results
        if row["program"] == program
        and row["approach"] == approach
    ]

    summary.append({
        "program": program,
        "approach": approach,
        "runs": len(values),
        "mean_seconds": round(statistics.mean(values), 6),
        "std_dev_seconds": round(
            statistics.pstdev(values), 6
        )
    })

with open(RESULT_DIR / "timing-summary.csv", "w", newline="") as f:
    writer = csv.DictWriter(f, fieldnames=summary[0].keys())
    writer.writeheader()
    writer.writerows(summary)

print("\n========== TIMING SUMMARY ==========")
for row in summary:
    print(
        f"{row['program']:10} {row['approach']:10} "
        f"Mean: {row['mean_seconds']:.6f}s  "
        f"SD: {row['std_dev_seconds']:.6f}s"
    )

print("\nSaved:")
print("timing-results/raw-times.csv")
print("timing-results/timing-summary.csv")
