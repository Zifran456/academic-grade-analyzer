# ENSE 375 – Software Testing and Validation
# Academic Grade Analyzer

**Team (Group 3):**  
* Zifran Chowdhury (Student ID: 200502201)  
* Gabriel Sampaga (Student ID: 200426525)  
* Mohammad Suhayb Hoolash (Student ID: 200510097)  

---

## Table of Contents
* [1 Introduction](#1-introduction)
* [2 Design Problem](#2-design-problem)
  * [2.1 Problem Definition](#21-problem-definition)
  * [2.2 Design Requirements](#22-design-requirements)
    * [2.2.1 Functions](#221-functions)
    * [2.2.2 Objectives](#222-objectives)
    * [2.2.3 Constraints](#223-constraints)
* [3 Solutions](#3-solutions)
  * [3.1 Solution 1](#31-solution-1)
  * [3.2 Solution 2](#32-solution-2)
  * [3.3 Final Solution](#33-final-solution)
    * [3.3.1 Components](#331-components)
    * [3.3.2 Environmental, Societal, Safety, and Economic Considerations](#332-environmental-societal-safety-and-economic-considerations)
    * [3.3.3 Test Cases and Results](#333-test-cases-and-results)
    * [3.3.4 Limitations](#334-limitations)
* [4 Team Work](#4-team-work)
  * [4.1 Meeting 1](#41-meeting-1)
  * [4.2 Meeting 2](#42-meeting-2)
  * [4.3 Meeting 3](#43-meeting-3)
  * [4.4 Meeting 4](#44-meeting-4)
  * [4.5 Meeting 5](#45-meeting-5)
* [5 Project Management](#5-project-management)
* [6 Conclusion and Future Work](#6-conclusion-and-future-work)
* [7 References](#7-references)
* [8 Appendix](#8-appendix)

---

## 1 Introduction
Calculating semester and cumulative grade point averages (GPAs) by hand can be confusing and lead to calculation errors for university students. Because courses often have different credit weights, manual calculations can give students an inaccurate picture of their overall academic standing. 

The Academic Grade Analyzer is an application designed to calculate accurate term and cumulative GPAs based on course grades and credit weights. It also evaluates academic standing flags such as Good Standing or Academic Probation. 

This report documents the design process for the application.

---

## 2 Design Problem

### 2.1 Problem Definition
University students frequently miscalculate their GPAs when managing multiple courses with varying credit weights. Relying on manual arithmetic or basic spreadsheets often introduces errors, preventing students from understanding their true standing until official grades are posted. Without a simple, reliable tool to evaluate marks, students risk unexpected academic warnings or probation.

The goal of this project is to build an Academic Grade Analyzer that accepts course marks and credit values, accurately computes weighted term and cumulative GPAs, and determines academic standing according to university grading policies. The application must be deterministic, easy to run, and structured to allow thorough software testing.

### 2.2 Design Requirements
The Academic Grade Analyzer shall be designed to provide students with an accurate and reliable method of analyzing their academic performance.

#### 2.2.1 Functions
The Academic Grade Analyzer shall provide the functionality required to accept, validate, and analyze student academic information. The following functional and non-functional requirements define the expected behaviour and characteristics of the system.

**Functional Requirements:**
- The system shall allow users to enter the course name, course mark, and corresponding value for each course.
- The system shall validate that entered marks and credit values are within ranges before performing calculations.
- The system shall calculate the weighted term GPA based on the marks and credit values provided by the user.
- The system shall calculate cumulative GPA using previously completed courses and their corresponding credit values.
- The system shall determine the user's academic standing based on the applicable university grading policies.
- The system shall provide clear results that allow users to understand how their GPA and academic standing were determined.
- The system shall produce the same results when provided with the same valid input data.

**Non-Functional Requirements:**
- The system shall perform deterministic calculations without relying on external services during normal operations.
- The system shall provide clear error messages when invalid or incomplete information is entered.
- The system shall be simple enough for a university student to use without specialized technical knowledge.
- The system shall be structured in a manner that allows its calculations, input validation, and academic-standing logic to be independently tested.
- The system shall not require users to provide unnecessary personal or sensitive information to perform GPA calculations.

#### 2.2.2 Objectives
The primary objective of the Academic Grade Analyzer is to provide university students with a simple and reliable tool for analyzing their academic performance. The system is intended to reduce errors associated with manual GPA calculations and help students better understand their academic standing.

**The objectives of the system are to:**
- Provide students with an accurate method of calculating weighted term and cumulative GPA.
- Account for differences in course credit values when analyzing academic performance.
- Help students understand how their GPA and academic standing are determined.
- Reduce the likelihood of calculation errors associated with manual GPA calculations.
- Provide a straightforward interface that allows students to analyze their academic performance without specialized technical knowledge.
- Present calculated results in a clear and understandable manner.

#### 2.2.3 Constraints
The design of the Academic Grade Analyzer is subject to the following constraints:

**Economic Factors**
- The application shall be developed using freely available development tools and shall not require paid external services for its core functionality.

**Security and Access**
- The application shall not require access to official university records or student information systems.
- The application shall minimize the collection of personal or sensitive information and only require information necessary to perform academic calculations.

**Reliability**
- The application shall produce consistent and deterministic GPA and academic-standing results when provided with the same valid input data.
- The application shall validate course marks and credit values before performing calculations to reduce the possibility of incorrect results.

**Ethics**
- The application shall apply the predefined grading scale and academic-standing rules consistently to all users.
- The application shall clearly identify calculated GPA and academic-standing results as estimates and shall not present them as official university records.

**Societal Impacts**
- The application shall serve as an analytical aid to help students better understand their academic performance.
- The application shall not be presented as a replacement for official university academic advising or academic records.

**Technical Constraints**
- GPA calculations shall account for different course credit values rather than treating all courses as equally weighted.
- The application shall perform its core GPA and academic-standing calculations without relying on external services during normal operation.

---

## 3 Solutions

These UML class diagrams show progressively better software designs for the same scope: entering course marks and credits, calculating weighted term and cumulative GPA, and determining academic standing. The first two use valid UML notation but deliberately weak architecture. Exact grading thresholds and academic-standing rules must be agreed before implementation.

### 3.1 Solution 1

```mermaid
classDiagram
direction TB
class GradeAnalyzerApp {
  +List~String~ courseNames
  +List~double~ marks
  +List~double~ credits
  +List~String~ termNames
  +double lastGPA
  +String standing
  +readInput()
  +addCourse()
  +editCourse()
  +removeCourse()
  +validateInput()
  +convertMarkToPoints(mark) double
  +calculateTermGPA(term) double
  +calculateCumulativeGPA() double
  +determineStanding() String
  +displayResults()
}
```

**Description:** Everything is stored and performed by one class: input, course data, validation, grading rules, GPA calculations, standing, and display.

**What is useful:** It is quick to understand and can work as an initial proof of concept. Both GPA calculations and credit weights are represented.

**Why the design is bad:**

- The class has too many responsibilities, violating the Single Responsibility Principle.
- Public fields allow callers to bypass validation and change data directly.
- Separate lists can become inconsistent. Removing a course name but forgetting its mark associates data with the wrong course.
- Calculations are mixed with input and display, making independent unit tests difficult.
- Changing the grading scale or interface requires changing the same class.
- Stored results can become stale after course data changes.

**Testing consequence:** A GPA test may need to initialize unrelated UI and application state. Failures are harder to isolate.

### 3.2 Solution 2

```mermaid
classDiagram
direction TB
class AnalyzerView {
  +readCourseInput()
  +onCalculate()
  +displayResults(gpa, standing)
  +displayError(message)
}
class GradeAnalyzer {
  -double lastGPA
  -String lastStanding
  +validateCourse(course) bool
  +convertMarkToPoints(mark) double
  +calculateTermGPA(term) double
  +calculateCumulativeGPA(terms) double
  +determineStanding(termGPA, cumulativeGPA) String
}
class Term {
  +String name
  +List~CourseRecord~ courses
  +addCourse(course)
  +removeCourse(course)
}
class CourseRecord {
  +String code
  +double mark
  +double credits
}
AnalyzerView --> GradeAnalyzer : invokes
AnalyzerView --> Term : edits directly
GradeAnalyzer ..> Term : reads
Term "1" *-- "0..*" CourseRecord : contains
```

**Description:** Course information is grouped into records, courses belong to terms, and the interface is separated from the analyzer.

**Improvements over Solution 1:**

- Each course keeps its code, mark, and credits together, removing the parallel-list problem.
- Terms explicitly group courses for term GPA; cumulative GPA can use multiple terms.
- Calculation methods are separated from display methods, making numerical tests easier.
- Named classes make the structure easier to understand and extend.

**Why it is still weak:**

- GradeAnalyzer still combines validation, mark conversion, GPA calculation, and standing rules.
- The view directly edits model data and invokes calculations, so there is no controller coordinating the workflow.
- Public marks, credits, and course lists allow invalid changes without validation.
- Grading and standing policies remain embedded in the analyzer.
- Cached GPA and standing can become stale after edits.

**Testing consequence:** Calculation tests improve, but policy changes and UI workflows remain coupled. Invalid data can enter the model through several routes.

### 3.3 Final Solution

```mermaid
classDiagram
direction TB
class AnalyzerView {
  +submitCourseInput()
  +requestAnalysis(termId)
  +displayResult(result)
  +displayError(message)
}
class AnalyzerController {
  +addCourse(termId, code, mark, credits)
  +editCourse(termId, index, code, mark, credits)
  +removeCourse(termId, index)
  +analyze(termId) AnalysisResult
}
class Transcript {
  -List~Term~ terms
  +addTerm(id, name)
  +getTerm(id) Term
  +getAllCourses() List~CourseRecord~
}
class Term {
  -String id
  -String name
  -List~CourseRecord~ courses
  +addCourse(course)
  +replaceCourse(index, course)
  +removeCourse(index)
  +getCourses() List~CourseRecord~
}
class CourseRecord {
  -String code
  -double mark
  -double credits
  +CourseRecord(code, mark, credits)
  +getMark() double
  +getCredits() double
}
class GPACalculator {
  +calculate(courses, gradingPolicy) double
}
class GradingPolicy {
  -List~GradeBand~ bands
  +validateMark(mark)
  +toGradePoint(mark) double
}
class StandingPolicy {
  -StandingRules rules
  +evaluate(termGPA, cumulativeGPA, transcript) String
}
class AnalysisResult {
  -double termGPA
  -double cumulativeGPA
  -double termCredits
  -double cumulativeCredits
  -String standing
  +getSummary() String
}
AnalyzerView --> AnalyzerController : submits requests
AnalyzerController --> AnalyzerView : presents results or errors
AnalyzerController --> Transcript : manages
Transcript "1" *-- "0..*" Term : contains
Term "1" *-- "0..*" CourseRecord : contains
AnalyzerController --> GPACalculator : calculates
AnalyzerController --> GradingPolicy : validates marks
GPACalculator ..> GradingPolicy : converts marks
AnalyzerController --> StandingPolicy : evaluates standing
AnalyzerController ..> AnalysisResult : creates
AnalyzerView ..> AnalysisResult : displays
```

**Description:** The view collects input and presents output. The controller coordinates requests. The model consists of transcript data and focused GPA, grading, and standing services. The controller delegates business rules rather than implementing them itself.

**Improvements over Solution 2:**

- The controller gives the UI a single entry point for adding, editing, removing, and analyzing courses.
- Private fields protect data. CourseRecord construction rejects a missing code, non-finite numbers, and invalid credit values; GradingPolicy validates marks against the chosen scale before records are accepted.
- Course records are immutable after construction. Editing replaces a record with a validated replacement. Collection getters return read-only views or copies.
- GPACalculator has one task: calculate weighted GPA. The same method handles a selected term's courses and all completed courses.
- GradingPolicy owns mark conversion; StandingPolicy owns academic-standing rules. Either policy can change without rewriting the UI or GPA formula.
- Each analysis creates an immutable AnalysisResult, avoiding shared cached results that silently become outdated. The UI refreshes or clears displayed results after an edit.
- Transcript, Term, and CourseRecord have explicit ownership and multiplicities.

**Why this is a good design for the project:** It supports MVC, limits coupling, and makes validation, calculations, standing rules, and controller workflows independently testable. It remains small enough for the stated application scope.

**Implementation rules:**

- Weighted GPA = sum of (grade points multiplied by GPA-eligible credits) divided by total GPA-eligible credits.
- An empty eligible course list produces a clear "GPA unavailable" response; it does not divide by zero or assume a GPA of zero.
- Retakes, pass/fail courses, rounding, grade boundaries, and standing thresholds must follow documented project policies.
- If standing depends on previous terms or standing, StandingPolicy uses the transcript history rather than GPA alone.
- GradeBand and StandingRules are configuration value types, omitted from this high-level diagram. No university thresholds are assumed here.

**Testing opportunities:** Test grade boundaries and invalid inputs; weighted GPA with unequal credits; term versus cumulative calculations; empty transcripts; policy decision tables; standing transitions where supported by the chosen policy; and controller-to-model integration.

#### Comparison

| Aspect | Solution 1 | Solution 2 | Solution 3 |
|---|---|---|---|
| Responsibilities | All in one class | UI separated; analyzer overloaded | UI, coordination, data, and policies separated |
| Course storage | Parallel lists | Course records grouped into terms | Encapsulated transcript, terms, and records |
| Validation | Easy to bypass | Still bypassable through public fields | Controlled entry and validated records |
| MVC | Absent | Partial separation | Explicit MVC structure |
| Policy changes | Edit the application class | Edit the analyzer | Edit the relevant policy |
| Unit testing | Difficult to isolate | Easier calculations | Independently testable components |

Notation: `+` means public, `-` means private, a solid arrow shows a navigable association, a dashed arrow shows a dependency, and the filled diamond means composition. `1` to `0..*` means one owner may contain zero or more child objects.

#### Usage Instructions

**Prerequisites:** Java 17+ and Apache Maven installed (or open the repository inside the course Dev Container).

1. **Run the automated test suite** from the repository root:

```bash
mvn clean test
```

2. **Run the interactive console application:**

```bash
mvn exec:java
```

3. **Use the console menu** to add terms, add/edit/remove courses (course code, percentage mark from `0.0` to `100.0`, and credits from `0.5` to `6.0`), and analyze a term to view term GPA, cumulative GPA, credit totals, and academic standing.

#### 3.3.1 Components

The Academic Grade Analyzer uses the Model-View-Controller (MVC) architecture. Its nine main components separate user interaction, application coordination, academic data, and calculation rules. This organization allows us to test each responsibility independently and then verify the interactions between components.

##### Components and their purposes

**Table 1. Main components of the final solution and the purpose of each.**

| Layer | Component | Main purpose |
|---|---|---|
| View | `AnalyzerView` | Collect course input and analysis requests, then display results or error messages. Keeping calculations outside the view allows the interface to change without changing academic rules. |
| Controller | `AnalyzerController` | Coordinate add, edit, remove, and analysis requests. It checks the target term or course, delegates validation and calculations, and supplies results to the view. |
| Model | `Transcript` | Organize academic terms and provide their combined course records for cumulative GPA calculations. |
| Model | `Term` | Group courses within one term and provide controlled operations to add, replace, or remove a course. This defines the course set used for term GPA. |
| Model | `CourseRecord` | Keep a course's code, mark, and credits together in an immutable record. Construction rejects missing codes, non-finite numbers, and invalid credits; edits require a validated replacement. |
| Model | `GPACalculator` | Calculate credit-weighted GPA using grade points supplied by `GradingPolicy`. The same calculation is reused for a selected term and the combined eligible courses. |
| Model | `GradingPolicy` | Validate marks against the chosen scale and convert them to grade points. Separating the scale from the formula allows grading rules to change independently. |
| Model | `StandingPolicy` | Evaluate academic standing from term GPA, cumulative GPA, and transcript history where required. It keeps standing rules separate from GPA arithmetic. |
| Model | `AnalysisResult` | Hold an immutable snapshot of GPAs, credit totals, and standing for the view to display. A new analysis produces a new result rather than modifying a shared cached result. |

Two supporting configuration types complete the design: `GradeBand` represents the mark intervals and grade points used by `GradingPolicy`, while `StandingRules` stores the conditions applied by `StandingPolicy`. They contain policy data rather than coordinating application behaviour.

##### Testing methods for each component

Table 2 identifies the selected testing methods and the behaviour each method verifies across the implemented components. Executed test results are summarized in Section 3.3.3 and detailed in [TESTING.md](TESTING.md).

**Table 2. Component testing methods and intended checks.**

| Component | Testing methods | Intended checks |
|---|---|---|
| `AnalyzerView` | Use-case and integration testing | Enter a course, request analysis, display a result, and display an input error. Confirm that an edit or removal clears or refreshes the previous result. |
| `AnalyzerController` | Equivalence-class, path, and integration testing | Exercise valid and invalid requests, missing terms, and invalid course indices. Check that rejected edits preserve existing records and that the correct services receive the selected data. |
| `Transcript` | Equivalence-class and integration testing | Cover zero, one, and multiple terms; retrieve an existing or missing term; verify that the combined collection includes each stored record once. Check that returned collections cannot modify internal storage. |
| `Term` | Boundary-value and state-transition testing | Test indices at the first and last positions and just outside the valid range. Follow empty → populated → edited → empty states and check the stored records after each operation. |
| `CourseRecord` | Equivalence-class and boundary-value testing | Check valid and blank codes, positive credits, zero and negative credits, and non-finite numeric values. Verify that accepted records cannot be changed through the public interface. |
| `GPACalculator` | Equivalence-class, path, and data-flow testing | Cover zero, one, and multiple eligible courses, including unequal credits. Check initialization and accumulation of weighted points and credits, the final division, and the no-eligible-credit path. Compare results with independent hand calculations. |
| `GradingPolicy` and `GradeBand` | Boundary-value and equivalence-class testing | Test a representative mark in each configured band, values immediately below, at, and above each boundary, and invalid marks. Verify conversion against the documented scale. |
| `StandingPolicy` and `StandingRules` | Decision-table and boundary-value testing; state-transition testing where history matters | Test every applicable combination of standing conditions and values around each threshold. If the policy uses earlier standing, test the permitted changes between standing states. |
| `AnalysisResult` | Equivalence-class checks in unit tests, plus integration testing | Check that supplied values are preserved and correctly summarized. Confirm that later edits and analyses do not mutate an earlier result object. |

JUnit 5 supports automated model, controller, and view tests. Integration tests connect the components, while use-case tests exercise complete console workflows. White-box paths and definition-use pairs were derived directly from the implemented `GPACalculator.calculate()` method, and boundary values and standing outcomes follow the documented 5-band 4.0 grading scale and 2.00 GPA standing threshold.

##### Component block diagram

Figure 1 groups the components by MVC layer. Solid labelled arrows indicate requests, access, or ownership; dotted arrows indicate results supplied for presentation. Return values from service calls are omitted to keep the diagram readable: GPA and standing values return to the controller, which constructs the result.

```mermaid
flowchart TB
    subgraph ViewLayer["View"]
        V["AnalyzerView"]
    end
    subgraph ControllerLayer["Controller"]
        C["AnalyzerController"]
    end
    subgraph ModelLayer["Model"]
        subgraph Records["Academic records"]
            T["Transcript"]
            TM["Term"]
            CR["CourseRecord"]
            T -->|contains| TM
            TM -->|contains| CR
        end
        subgraph Services["Calculations and policies"]
            G["GPACalculator"]
            P["GradingPolicy"]
            S["StandingPolicy"]
            GB["GradeBand"]
            SR["StandingRules"]
            G -->|converts marks through| P
            P -->|uses| GB
            S -->|uses| SR
        end
        R["AnalysisResult"]
    end
    V -->|submits course and analysis requests| C
    C -->|manages and retrieves courses| T
    C -->|validates marks| P
    C -->|supplies eligible courses| G
    C -->|supplies GPAs and history| S
    C -->|creates| R
    C -.->|presents result or error| V
    R -.->|provides display values| V
```

**Fig. 1. Block diagram showing the components and their interactions in the final MVC design.**

##### How the components interact

1. **Add or edit a course:** The view sends input to the controller. The controller checks the target term and course index where applicable, validates the mark through `GradingPolicy`, and constructs a `CourseRecord`. The appropriate `Term` is updated only after validation succeeds. A failed request produces an error without changing the stored course.
2. **Remove a course:** The controller locates the term and validates the index before requesting removal. The view clears or refreshes the previous analysis so an outdated GPA is not presented as current.
3. **Calculate GPA:** The controller obtains the selected term's courses and the transcript's combined courses. It passes the eligible records to `GPACalculator`, which uses `GradingPolicy` to convert marks and calculates `sum(grade points × credits) / sum(credits)` for each course set.
4. **Evaluate and display results:** The controller supplies available GPAs and any required history to `StandingPolicy`. It packages the outputs in `AnalysisResult` for the view. If a course set has no eligible credits, the workflow reports its GPA as unavailable instead of dividing by zero or substituting zero; standing must not be evaluated using a fabricated GPA.

#### 3.3.2 Environmental, Societal, Safety, and Economic Considerations

The Academic Grade Analyzer was designed with environmental, societal, safety, and economic considerations in mind. Although the application primarily focuses on calculating student GPAs and determining academic standing, these factors are important in ensuring that the system is accessible, reliable, and practical for university students.

**Environmental Considerations**

The Academic Grade Analyzer is a software-based application that does not require any additional physical hardware or materials to operate. Students can perform GPA calculations without relying on handwritten calculations or printed academic records. This can reduce unnecessary paper consumption.

The application is also designed to perform its calculations locally without relying on external services during normal operation. This keeps the system relatively lightweight and avoids unnecessary network communications. Although the application still requires electricity and a computer, its environmental impact is relatively small.

**Societal Considerations**

The Academic Grade Analyzer has a limited societal impact since its primary use is to assist students in calculating their GPAs. Its main benefit is providing a convenient way for students to check their academic performance without having to manually calculate weighted grades.

The application is designed to be straightforward to use and does not require specialized technical knowledge. It also avoids collecting unnecessary personal information.

While the application may be useful for individual students, it is not expected to have a significant impact on society as a whole. It is intended to be a supplementary academic planning tool rather than a replacement for official university records or academic advising. Calculated results are therefore presented as estimates.

**Safety Considerations**

The Academic Grade Analyzer's main safety concerns involve the accuracy of its calculations, protection of user information, and prevention of misleading results. Incorrect GPA calculations or academic-standing classifications could cause students to misunderstand their academic progress.

To reduce this risk, the application validates course marks and credit values before performing calculations. Invalid or incomplete inputs produce clear error messages rather than incorrect results.

The application also handles situations where a GPA cannot be calculated, such as when no eligible courses are entered. In these cases, the system indicates that the GPA is unavailable rather than displaying an inaccurate value.

Additionally, the application produces consistent, deterministic results when provided with the same valid inputs. Automated software testing is used to verify the accuracy of GPA calculations, input validation, and academic-standing classifications.

**Economic Considerations**

The Academic Grade Analyzer is developed using freely available development tools, without requiring paid external services for its core functionality.

The application also performs its calculations without connecting to official university databases or other external systems. This reduces potential costs associated with maintaining servers, accessing external services, or managing additional infrastructure.

The selected Model-View-Controller (MVC) architecture also provides economic benefits from a development perspective. By separating the user interface, calculation logic, and academic policies, individual components can be modified and tested without requiring major changes to the entire application. This reduces the time and effort needed for debugging, maintenance, and future improvements.

Overall, these considerations influenced the selection of a design that prioritizes accessibility, affordability, reliability, and maintainability while meeting the project's functional requirements.

#### 3.3.3 Test Cases and Results

To verify that the Academic Grade Analyzer satisfies its functional and non-functional requirements, we built an automated **JUnit 5** test suite executed via Maven (`mvn clean test`). The suite tests all 12 Java source files across 9 test classes and covers all eight required testing methods: **Path Testing**, **Data Flow Testing**, **Boundary Value Analysis (BVA)**, **Equivalence Class Testing (ECT)**, **Decision Table Testing (DTT)**, **State Transition Testing**, **Integration Testing**, and **Use Case Testing**.

Full technical test specifications, including the Control Flow Graph (CFG), def-use tables, boundary values, equivalence partitions, decision table, state-transition tables, integration scenarios, and use-case scripts, are documented in [TESTING.md](TESTING.md).

##### Summary

All automated tests were executed on the merged `main` branch using `mvn clean test`. The full suite completed in **6.572 seconds** with **146 of 146 tests passing** (0 failures, 0 errors, 0 skipped).

| Test Class | Testing Method(s) Applied | Tests Run | Passed | Failed | Result |
| :--- | :--- | :---: | :---: | :---: | :---: |
| `GPACalculatorWhiteBoxTest` | Path Testing, Data Flow Testing, ECT | 11 | 11 | 0 | Pass |
| `CourseRecordTest` | BVA, ECT | 21 | 21 | 0 | Pass |
| `GradingPolicyTest` | BVA, ECT | 37 | 37 | 0 | Pass |
| `TermTest` | BVA, State Transition Testing | 22 | 22 | 0 | Pass |
| `TranscriptTest` | ECT, Unit Testing | 14 | 14 | 0 | Pass |
| `StandingPolicyTest` | Decision Table Testing, BVA, State Transition Testing | 17 | 17 | 0 | Pass |
| `AnalysisResultTest` | ECT, Immutability & Summary Formatting | 9 | 9 | 0 | Pass |
| `AnalyzerIntegrationTest` | Integration Testing (Controller + Model) | 9 | 9 | 0 | Pass |
| `AnalyzerUseCaseTest` | Use Case Testing (Simulated Console I/O) | 6 | 6 | 0 | Pass |
| **Total** | **All 8 Required Testing Methods** | **146** | **146** | **0** | **Pass** |

##### Representative Test Cases (Expected vs. Actual Results)

The table below summarizes representative executed test cases from each testing method, comparing expected outcomes against actual observed results.

| ID | Testing Method | Target & Scenario | Input(s) | Expected Output | Actual Output | Status |
| :---: | :--- | :--- | :--- | :--- | :--- | :---: |
| **TP2** | Path & Data Flow | `GPACalculator.calculate()` on an empty course list | `courses = []` | `OptionalDouble.empty()` (no divide-by-zero) | `OptionalDouble.empty()` | Pass |
| **TP6** | Path & Data Flow | `GPACalculator.calculate()` across 3 unequal-credit courses | `(85.0, 3.0)`, `(65.0, 1.5)`, `(55.0, 4.5)` | `19.5 / 9.0` ($\approx 2.17$) | `2.1666666667` | Pass |
| **BVA-1** | BVA | `CourseRecord` credit weight just below minimum (`0.5`) | `credits = 0.4` | Throws `IllegalArgumentException` | `IllegalArgumentException` thrown | Pass |
| **BVA-2** | BVA | `GradingPolicy` B/A band cutoff (`80.00`) | `mark = 79.99`, `80.00` | `3.0` (B), `4.0` (A) | `3.0`, `4.0` | Pass |
| **EC17** | ECT | `Transcript.addTerm()` duplicate term ID after trimming | `"  FALL-2026  "` after `"FALL-2026"` | Throws `IllegalArgumentException` | `IllegalArgumentException` thrown | Pass |
| **DTT-7** | Decision Table | `StandingPolicy` on probation with term GPA below `2.00` | `ACADEMIC_PROBATION`, Term `1.99`, Cumul. `2.01` | `ACADEMIC_SUSPENSION` | `ACADEMIC_SUSPENSION` | Pass |
| **ST-1** | State Transition | `StandingPolicy` multi-term recovery from probation | Term GPAs in order: `1.00`, `4.00` | `GOOD_STANDING` → `ACADEMIC_PROBATION` → `GOOD_STANDING` | Probation after Term 1; Good Standing after Term 2 | Pass |
| **IT4** | Integration | `AnalyzerController.editCourse()` rejects invalid mark without altering stored record | Edit `85` to `101`, then analyze `FALL` | Rejects edit; term GPA stays `4.00` | Rejected edit; term GPA remained `4.00` | Pass |
| **UC3** | Use Case | Remove the last course via console menu and analyze term | Remove index `0` in `FALL`, analyze `FALL` | Console output contains `GPA unavailable` | Console output contained `GPA unavailable` | Pass |
| **UC4** | Use Case | Enter a non-numeric mark through console menu | Course `STAT251`, mark `abc` | Console prints `Error: Mark must be a number.` | Console printed expected error message | Pass |

#### 3.3.4 Limitations

While the Academic Grade Analyzer handles weighted GPA calculations, input validation, and academic standing, the current version has a few limitations:

* **Manual Data Entry Only:** The application runs offline and does not connect to official university systems. Users have to type in their own course codes, marks, and credits, so typos can affect the results. All outputs are estimates and do not replace official university records or advising.
* **No Saved Data:** All terms and courses are stored in memory only. Closing the application clears everything, and there is no way to save or load transcripts from a file or database.
* **Basic Grading and Standing Rules:** The app uses a fixed 5-band 4.0 scale (`A` to `F`) and a `2.00` GPA standing threshold. It does not support more complex university rules like course retakes, pass/fail (`CR`/`NC`) exclusions, transfer credits, or plus/minus grades.
* **No Degree or Prerequisite Checks:** The tool calculates GPAs and standing, but it does not track graduation requirements or course prerequisites.
* **Console-Only Interface:** `AnalyzerView` uses a text-based console menu instead of a graphical interface (GUI). While this keeps the program simple and easy to test automatically, it is more basic to use than a desktop or web app.

---

## 4 Team Work

Our group divided tasks evenly across design, coding, testing, and documentation, and held regular meetings to track our progress for each course milestone.

### 4.1 Meeting 1
**Time:** September 14, 2026, 2:00 PM to 2:45 PM  
**Agenda:** Topic Selection and Initial Task Distribution

| Team Member | Previous Task | Completion State | Next Task |
| :--- | :--- | :---: | :--- |
| Zifran Chowdhury | N/A | N/A | Set up repository and help draft problem definition |
| Gabriel Sampaga | N/A | N/A | Research project scope and help draft requirements |
| Mohammad Suhayb Hoolash | N/A | N/A | Draft project constraints and initial `README.md` |

### 4.2 Meeting 2
**Time:** October 4, 2026, 3:00 PM to 4:30 PM  
**Agenda:** Review Requirements and Plan Design Solutions

| Team Member | Previous Task | Completion State | Next Task |
| :--- | :--- | :---: | :--- |
| Zifran Chowdhury | Repository setup and problem definition | 100% | Work on initial design alternatives and diagrams |
| Gabriel Sampaga | Requirements draft | 100% | Work on design alternatives and component planning |
| Mohammad Suhayb Hoolash | Constraints and initial `README.md` | 100% | Help draft final MVC design and comparison table |

### 4.3 Meeting 3
**Time:** October 30, 2026, 7:00 PM to 8:50 PM  
**Agenda:** Finalize MVC Design and Divide Coding and Testing Tasks

| Team Member | Previous Task | Completion State | Next Task |
| :--- | :--- | :---: | :--- |
| Zifran Chowdhury | Initial design alternatives and diagrams | 100% | Set up Maven project, core model classes, and unit tests |
| Gabriel Sampaga | Design alternatives and component planning | 100% | Start assigned model classes, unit tests, and `TESTING.md` updates |
| Mohammad Suhayb Hoolash | Final MVC design and comparison table | 100% | Finish considerations draft and start controller/view implementation |

### 4.4 Meeting 4
**Time:** November 25, 2026, 1:00 PM to 5:00 PM  
**Agenda:** Implementation and Testing Progress Check-In

| Team Member | Previous Task | Completion State | Next Task |
| :--- | :--- | :---: | :--- |
| Zifran Chowdhury | Maven setup and core model classes | 100% | Support branch reviews, white-box tests, and report updates |
| Gabriel Sampaga | Assigned model classes and tests | 100% | Finish remaining model tests and `TESTING.md` sections |
| Mohammad Suhayb Hoolash | Controller/view implementation and considerations | 100% | Finish integration/use-case tests and `TESTING.md` sections |

### 4.5 Meeting 5
**Time:** December 5, 2026, 8:00 PM to 11:15 PM  
**Agenda:** Finalize Report, Presentation Slides, and Demo Video

| Team Member | Previous Task | Completion State | Next Task |
| :--- | :--- | :---: | :--- |
| Zifran Chowdhury | Support branch reviews, white-box tests, and report updates | 100% | Work on presentation slides and formatting |
| Gabriel Sampaga | Finish remaining model tests and TESTING.md sections | 100% | Edit the presentation video |
| Mohammad Suhayb Hoolash | Finish integration/use-case tests and TESTING.md sections | 100% | Finish remaining report sections and assist with slides and video |

---

## 5 Project Management

Our project ran from September 10, 2026 to December 7, 2026, following the course deliverable deadlines. Once our main MVC design and Maven setup were done, we worked on documentation (`T6` and `T9`) at the same time as coding (`T7` and `T8`) so everyone could keep making progress without waiting on each other.

### Gantt Chart

```mermaid
gantt
    title Academic Grade Analyzer Project Schedule (Fall 2026)
    dateFormat YYYY-MM-DD
    axisFormat %b %d

    section Planning & Design
    T1 Problem Definition                 :crit, t1, 2026-09-10, 7d
    T2 Requirements & Constraints         :crit, t2, after t1, 7d
    T3 Solutions 1 & 2 Design             :crit, t3, after t2, 14d
    T4 Final MVC Design                   :crit, t4, after t3, 21d

    section Coding & Testing
    T5 Maven Setup & Core GPA Classes     :crit, t5, after t4, 14d
    T7 Term, Transcript & Standing        :crit, t7, after t5, 12d
    T8 Controller, View & Full Tests      :crit, t8, after t7, 7d

    section Documentation
    T6 Considerations & README            :t6, after t4, 10d
    T9 Core TESTING.md Draft              :t9, after t5, 8d

    section Wrap-Up
    T10 Merge Branches & Finalize Report  :crit, t10, after t8, 4d
    T11 Slides, Video & Submission        :crit, t11, after t10, 2d
```

**Fig. 2. Gantt chart showing our project timeline. Tasks highlighted in red are on the critical path.**

### Tasks, Predecessors, and Slack Time

| Task | Description | Duration | Predecessor(s) | Slack Time | On Critical Path? |
| :---: | :--- | :---: | :---: | :---: | :---: |
| **T1** | Problem Definition (Section 2.1) | 7 days | None | 0 days | Yes |
| **T2** | Requirements and Constraints (Section 2.2) | 7 days | T1 | 0 days | Yes |
| **T3** | Solutions 1 and 2 (Sections 3.1–3.2) | 14 days | T2 | 0 days | Yes |
| **T4** | Final MVC Design (Section 3.3.1) | 21 days | T3 | 0 days | Yes |
| **T5** | Maven Setup and Core GPA Model + Tests | 14 days | T4 | 0 days | Yes |
| **T6** | Section 3.3.2 Considerations and `README.md` | 10 days | T4 | 23 days | No |
| **T7** | `Term`, `Transcript`, and `StandingPolicy` + Tests | 12 days | T5 | 0 days | Yes |
| **T8** | Controller, View, Integration, and Use-Case Tests | 7 days | T7 | 0 days | Yes |
| **T9** | Core `TESTING.md` Draft | 8 days | T5 | 11 days | No |
| **T10** | Merge Branches, Run All 146 Tests, Finish Reports | 4 days | T6, T8, T9 | 0 days | Yes |
| **T11** | Presentation Slides, Demo Video, and Final Submission | 2 days | T10 | 0 days | Yes |

### Critical Path

* **Critical Path:** `T1 -> T2 -> T3 -> T4 -> T5 -> T7 -> T8 -> T10 -> T11` (88 days total)
* **Tasks with Slack:** `T6` (23 days) and `T9` (11 days) had extra flexibility because they were written during the same period as coding before the final merge (`T10`). Any delay on the critical path tasks would have pushed back our final submission.
  
---

## 6 Conclusion and Future Work

### Conclusion

We built the Academic Grade Analyzer to meet all of our planned functions, objectives, and constraints. Starting from a rough single-class design (Solution 1) and a partial split (Solution 2), we settled on a clean Model-View-Controller (MVC) structure in Java with Maven. Separating the console menu (`AnalyzerView`), workflow coordination (`AnalyzerController`), course data (`Transcript`, `Term`, `CourseRecord`), and GPA/standing rules (`GradingPolicy`, `GPACalculator`, `StandingPolicy`, `AnalysisResult`) made the code much easier to organize and test.

Using Test-Driven Development (TDD), we verified the program with all eight required testing methods: Path Testing, Data Flow Testing, Boundary Value Analysis, Equivalence Class Testing, Decision Table Testing, State Transition Testing, Integration Testing, and Use Case Testing. All 146 automated JUnit tests across 9 test classes pass with 0 failures and 0 errors. The finished app calculates credit-weighted term and cumulative GPAs accurately, catches bad inputs without breaking stored courses, handles empty terms cleanly instead of dividing by zero, and determines academic standing offline.

### Future Work

Based on the limitations listed in Section 3.3.4, a few practical improvements could be added in future versions:

* **Saving and Loading Data:** Add file save/load support (such as JSON or CSV) so students do not lose their terms and courses when closing the app.
* **Graphical User Interface (GUI):** Build a simple desktop or web interface on top of `AnalyzerController`. Because the GPA math and rules are already separated in the Model, the console menu can be swapped out without rewriting the core logic.
* **More Realistic University Rules:** Expand `GradingPolicy` and `StandingPolicy` to handle plus/minus grades, course retakes, pass/fail (`CR`/`NC`) courses, and transfer credits.
* **Goal Tracking:** Add a "what-if" GPA calculator so students can see what marks they need in upcoming courses to reach a target GPA or stay in good standing.

---

## 7 References

[1] University of Regina, *ENSE 375 Software Testing and Validation Lab Materials*, Fall 2026.

[2] JUnit Team, [*JUnit 5 Release Notes*, version 5.10.1](https://docs.junit.org/5.10.1/release-notes/), Nov. 2023.

[3] Apache Software Foundation, [“Introduction to the Build Lifecycle,”](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html) *Apache Maven Documentation*.

[4] M. Fowler, [“Test Driven Development,”](https://www.martinfowler.com/bliki/TestDrivenDevelopment.html) Dec. 11, 2023.

---

## 8 Appendix

### Appendix A: Running the Application

Run the following commands from the project root using Java 17 and Maven:

```bash
mvn clean test
mvn compile exec:java
```

The first command runs the automated JUnit suite. The second compiles and starts the console application.

### Appendix B: Sample GPA Calculation

This example shows how to add a term, enter a course, and analyze the result from the console menu.

| Step | Menu option | Input | Expected result |
| :---: | :--- | :--- | :--- |
| 1 | `1` — Add Term | Term ID `FALL`, term name `Fall` | The term is added. |
| 2 | `2` — Add Course | Term ID `FALL`, course `ENSE375`, mark `85`, credits `3` | The course is added to `FALL`. |
| 3 | `5` — Analyze Term | Term ID `FALL` | Term GPA `4.00`, cumulative GPA `4.00`, term and cumulative credits `3.0`, and `GOOD_STANDING`. |
| 4 | `6` — Exit | None | The application exits. |

A mark of `85` maps to `4.00` grade points under the project’s grading scale. With one 3-credit course, both GPAs are `(4.00 × 3) / 3 = 4.00`.

### Appendix C: Supporting Test Evidence

The complete test cases and observed outcomes are recorded in [TESTING.md](TESTING.md) [2]. Section 7 of that file documents the nine controller integration tests, and Section 8 documents the six console use-case tests.

### Appendix D: Presentation Video & Live Demo

YouTube Presentation: [Watch our ENSE 375 Presentation & Demo](https://youtu.be/3NERyX3PauM?si=hC5p6sW3kUdIGQB5)
