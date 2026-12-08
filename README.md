<div align="center">

# 🎓 Academic Grade Analyzer

An application for calculating credit-weighted term and cumulative GPAs and evaluating academic standing.

**ENSE 375 · Software Testing and Validation · University of Regina**

</div>

---

## Overview

Calculating a GPA manually across courses with different credit weights is error-prone and makes it difficult to track academic standing across terms. **Academic Grade Analyzer** separates user interaction, academic records, GPA arithmetic, and policy rules into independent **Model-View-Controller (MVC)** components developed using **Test-Driven Development (TDD)** so each part can be maintained and tested in isolation.

## Video Presentation

Our project presentation covers the design, implementation,
and testing of the Academic Grade Analyzer.

[Watch our video presentation on YouTube](https://youtu.be/3NERyX3PauM)

## Key Capabilities

- **Course & Term Management:** Add, edit, and remove course records organized by academic term.
- **Input Validation:** Reject blank course codes, out-of-range marks, and invalid credit weights before updating records.
- **Weighted GPA Calculation:** Compute credit-weighted term and cumulative GPAs using a 5-band 4.0 grading scale.
- **Academic Standing Evaluation:** Determine standing (`GOOD_STANDING`, `ACADEMIC_PROBATION`, `ACADEMIC_SUSPENSION`) based on term GPA, cumulative GPA, and term history.
- **Clear Feedback:** Report results or validation errors directly to the user without relying on external services.

## Architecture & Tech Stack

- **Language:** Java 17
- **Build Tool:** Maven
- **Testing Framework:** JUnit 5
- **Architecture:** Model-View-Controller (MVC)
  - `model` — `CourseRecord`, `Term`, `Transcript`, `GradeBand`, `GradingPolicy`, `GPACalculator`, `StandingRules`, `StandingPolicy`, `AnalysisResult`
  - `controller` — `AnalyzerController`
  - `view` — `AnalyzerView`

## Getting Started

**Prerequisites:** Java 17+ and Maven.

```bash
# Clone the repository
git clone <repository-url>
cd <repository-folder>

# Run the automated test suite
mvn clean test

# Run the application
mvn exec:java
```

## 📄 Documentation

| File | Description |
| :--- | :--- |
| [REPORT.md](REPORT.md) | Problem definition, design requirements, architectural alternatives, component breakdown, and project management. |
| [TESTING.md](TESTING.md) | Test plan covering Path, Data Flow, Boundary Value, Equivalence Class, Decision Table, State Transition, Integration, and Use Case testing. |

## Team

- **Zifran Chowdhury**
- **Gabriel Sampaga**
- **Mohammad Suhayb Hoolash**

---

<div align="center">

*Calculated GPAs and academic standing results are unofficial estimates and do not replace official University of Regina records or academic advising.*

</div>
