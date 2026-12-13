import csv
import glob
import statistics
import subprocess
import xml.etree.ElementTree as ET
from pathlib import Path

REPEATS = 5
EXPECTED_TESTS = 69
EXPECTED_REPORTS = 8

raw_dir = Path("timing-results")
raw_dir.mkdir(exist_ok=True)

raw_results = []

for repetition in range(1, REPEATS + 1):
    print(f"\nCombined timing repetition {repetition}/{REPEATS}")

    subprocess.run(["mvn", "-q", "clean", "test"], check=True)

    report_files = glob.glob("target/surefire-reports/TEST-*.xml")

    if len(report_files) != EXPECTED_REPORTS:
        raise RuntimeError(f"Expected 8 reports, found {len(report_files)}")

    total_tests = 0
    total_time = 0.0

    for report in report_files:
        root = ET.parse(report).getroot()
        total_tests += int(root.attrib["tests"])
        total_time += float(root.attrib["time"])

    if total_tests != EXPECTED_TESTS:
        raise RuntimeError(f"Expected 69 tests, found {total_tests}")

    raw_results.append({
        "repetition": repetition,
        "tests": total_tests,
        "execution_time_seconds": total_time
    })

    print(f"Tests: {total_tests}")
    print(f"Execution time: {total_time:.6f} seconds")

with open(raw_dir / "combined-raw-times.csv", "w", newline="") as f:
    writer = csv.DictWriter(f, fieldnames=[
        "repetition", "tests", "execution_time_seconds"
    ])
    writer.writeheader()
    writer.writerows(raw_results)

times = [r["execution_time_seconds"] for r in raw_results]

mean_time = statistics.mean(times)
sd_time = statistics.pstdev(times)

with open(raw_dir / "combined-timing-summary.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow([
        "tests", "repetitions", "mean_seconds", "population_sd_seconds"
    ])
    writer.writerow([69, 5, f"{mean_time:.6f}", f"{sd_time:.6f}"])

print("\nCOMBINED TIMING COMPLETED")
print(f"Mean: {mean_time:.6f} seconds")
print(f"Population SD: {sd_time:.6f} seconds")
