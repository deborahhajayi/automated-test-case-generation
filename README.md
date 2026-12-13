### Automated Test Case Generation

## AI Usage declaration
AI was used in correcting grammar in my report, was used in explaining concepts, setting up packages, troubleshooting technical issues.

## Project Overview

This project compares three automated test case generation techniques: Combinatorial Testing (CT), Category-Partition Testing (CPT), and Metamorphic Testing (MT).

The techniques are evaluated using two Java applications:

- Quadratic Equation Solver

- Date Format Converter

## Technologies:

- Java 11

- Maven

- JUnit 5

- JaCoCo

- PIT Mutation Testing

## Project Structure
- src/main/java/: Application source code.

- src/test/java/: Baseline tests and CT, CPT, and MT implementations.

- coverage-results/: CSV summaries of code coverage results.

- jacoco-results/: Detailed JaCoCo HTML and XML reports.

- jacoco-exec/: JaCoCo execution data files.

- mutation-results/: PIT mutation testing reports.

- timing-results/: Raw timing measurements and timing summaries.

- replication-results/: Replication logs and combined coverage reports.

- replication-output.log: Output from the complete replication run.

- replicate-all.sh: Main script for running the complete experiment.

- run-coverage.sh: Script for generating coverage results.

- run-mutation.sh: Script for running individual mutation testing experiments.

- run-combined-mutation.sh: Script for running combined mutation testing.

- measure-times.py: Script for measuring individual test execution times.

- measure-combined-time.py: Script for measuring combined test execution time.

- pom.xml: Maven configuration and dependencies.

## Replication Instructions

1. Prerequisites

Ensure the following are installed:

- Java Development Kit (JDK) 11

- Apache Maven 3.10.2 or compatible version

- Python 3

Verify the installations:

java -version
mvn -version
python3 --version

2. Clone the Repository

Clone the repository and navigate into the project directory:

git clone https://github.com/deborahhajayi/automated-test-case-generation.git 
cd automated-test-case-generation

3. Run the Complete Replication

From the project root directory, execute:

chmod +x replicate-all.sh
./replicate-all.sh

The script runs the experiments on both applications using all four testing approaches:

- Baseline Testing

- Combinatorial Testing (CT)

- Category-Partition Testing (CPT)

- Metamorphic Testing (MT)

It generates test execution, code coverage, mutation testing, and timing results.

4. Review the Results

After the script completes, the generated results can be found in the following directories:

- Raw timing measurements: timing-results/raw-times.csv

- Coverage summaries: coverage-results/

- Detailed JaCoCo reports: jacoco-results/

- Mutation testing reports: mutation-results/

- Replication logs and combined coverage reports: replication-results/

The complete replication output is also saved in:

replication-output.log

5. View Detailed Reports

JaCoCo reports are available as HTML files within jacoco-results/. Open the relevant index.html file in a browser to view detailed code coverage information.

PIT reports are available as HTML files within mutation-results/. Open the relevant index.html file to inspect killed, survived, and no-coverage mutants.

Complete Replication Command

To reproduce the complete experiment, run the following command from the project root directory:

./replicate-all.sh

