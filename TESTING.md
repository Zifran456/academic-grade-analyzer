# ENSE 375 – Test Plan
**Project:** Academic Grade Analyzer  
**Team:** Zifran Chowdhury, Gabriel Sampaga, Mohammad Suhayb Hoolash  

## How to Run the Tests
Run all automated JUnit 5 tests from the project root using Maven:
```bash
mvn clean test
```

## Overview of Testing Methods

| Testing Method | What It Tests | Test File | Status |
| :--- | :--- | :--- | :--- |
| **1. Path Testing** | Every route through `GPACalculator.calculate()` | `GPACalculatorWhiteBoxTest.java` | Complete |
| **2. Data Flow Testing** | How totals are updated and used in `GPACalculator.calculate()` | `GPACalculatorWhiteBoxTest.java` | Complete |
| **3. Boundary Value Analysis (BVA)** | Edge limits in `CourseRecord`, `GradingPolicy`, and `Term` | `CourseRecordTest.java`, `GradingPolicyTest.java`, `TermTest.java` | Complete |
| **4. Equivalence Class Testing (ECT)** | Valid and invalid input groups across model classes | `CourseRecordTest.java`, `GradingPolicyTest.java`, `GPACalculatorWhiteBoxTest.java`, `TranscriptTest.java`, `AnalysisResultTest.java` | Complete |
| **5. Decision Table Testing (DTT)** | GPA rule combinations in `StandingPolicy` | `StandingPolicyTest.java` | Complete |
| **6. State Transition Testing** | Standing changes across terms and `Term` list changes | `StandingPolicyTest.java`, `TermTest.java` | Complete |
| **7. Integration Testing** | `AnalyzerController` working with all Model classes | `AnalyzerIntegrationTest.java` | Complete |
| **8. Use Case Testing** | Full user workflows in `AnalyzerView` + `AnalyzerController` | `AnalyzerUseCaseTest.java` | Complete |

---

## 1. Path Testing (White-Box)
**Target Method:** `GPACalculator.calculate(List<CourseRecord> courses, GradingPolicy gradingPolicy)`  
**Test File:** `src/test/java/com/gradeanalyzer/model/GPACalculatorWhiteBoxTest.java`

Path testing checks every branch and loop route through the GPA calculation code, including error checks, an empty course list, a single course, and multiple courses.

### Control Flow Graph (CFG)
```mermaid
flowchart TD
    N1["1: Is courses or policy null?"]
    N1 -- Yes --> N2(["2: Throw IllegalArgumentException"])
    N1 -- No --> N3["3: Set weightedPointsSum = 0 and totalCredits = 0"]
    N3 --> N4["4: Loop over each course in courses"]
    N4 -- Next course --> N5["5: Is course null?"]
    N4 -- Loop finished --> N8["8: Is totalCredits == 0.0?"]
    N5 -- Yes --> N6(["6: Throw IllegalArgumentException"])
    N5 -- No --> N7["7: Add (gradePoint * credits) and credits to totals"]
    N7 --> N4
    N8 -- Yes --> N9(["9: Return empty (GPA unavailable)"])
    N8 -- No --> N10(["10: Return weightedPointsSum / totalCredits"])
```

### Tested Paths

| ID | Route Through CFG | Scenario Tested | JUnit Test Method | Expected Result |
| :---: | :--- | :--- | :--- | :--- |
| **TP1** | `1 -> 2` | `courses` or `policy` is `null` | `Calculate_NullCoursesList_ThrowsIllegalArgumentException` | Throws `IllegalArgumentException` |
| **TP2** | `1 -> 3 -> 4 -> 8 -> 9` | Empty course list (0 loop runs) | `Calculate_EmptyCourseList_ReturnsEmptyOptional` | Returns empty (`GPA unavailable`) |
| **TP3** | `1 -> 3 -> 4 -> 5 -> 6` | First item in list is `null` | `Calculate_ListContainingNullCourse_ThrowsIllegalArgumentException` | Throws `IllegalArgumentException` |
| **TP4** | `1 -> 3 -> 4 -> 5 -> 7 -> 4 -> 5 -> 6` | Valid course followed by `null` | `Calculate_ValidCourseFollowedByNullCourse_ThrowsIllegalArgumentException` | Throws `IllegalArgumentException` |
| **TP5** | `1 -> 3 -> 4 -> 5 -> 7 -> 4 -> 8 -> 10` | Single course (1 loop run) | `Calculate_SingleCourse_ReturnsExactGradePoint` | `4.0` |
| **TP6** | `1 -> 3 -> 4 -> (5 -> 7 -> 4)x3 -> 8 -> 10` | 3 courses with unequal credits | `Calculate_MultipleCoursesWithUnequalCredits_ReturnsWeightedAverage` | `19.5 / 9.0` (about `2.17`) |

**Coverage Summary:** Every node, every branch edge, and every reachable prime path in the graph is covered by TP1–TP6. (Skipping the loop cannot reach Node 10 because `totalCredits` stays `0.0`, and running Node 7 cannot reach Node 9 because every valid course adds at least `0.5` credits.)

---

## 2. Data Flow Testing (White-Box)
**Target Method:** `GPACalculator.calculate()`

Data flow testing tracks our two main running totals: `weightedPointsSum` and `totalCredits`. This is to make sure every time a value is set (`def`), it reaches the place where it is read (`use`) without being lost or overwritten by mistake.

### Where Each Variable Is Set and Used

| Variable | Where It Is Set (`def`) | Where It Is Read (`use`) |
| :--- | :--- | :--- |
| `weightedPointsSum` | Node 3 (starts at `0.0`), Node 7 (updated with `+=`) | Node 7 (added to), Node 10 (divided by `totalCredits`) |
| `totalCredits` | Node 3 (starts at `0.0`), Node 7 (updated with `+=`) | Node 7 (added to), Node 8 (checked for `== 0.0`), Node 10 (divisor) |

### Def-Use Paths Tested

| Variable | Path (Set -> Used) | What This Verifies | Covered By |
| :--- | :--- | :--- | :--- |
| `weightedPointsSum` | `3 -> 4 -> 5 -> 7` | Starting value `0.0` is used in the first course addition | TP4, TP5, TP6 |
| `weightedPointsSum` | `7 -> 4 -> 5 -> 7` | Updated total carries over into the next loop pass | TP6 |
| `weightedPointsSum` | `7 -> 4 -> 8 -> 10` | Final total is used in the GPA division | TP5, TP6 |
| `totalCredits` | `3 -> 4 -> 8 -> 9` | Starting `0.0` triggers the empty-GPA check (no divide-by-zero) | TP2 |
| `totalCredits` | `3 -> 4 -> 5 -> 7` | Starting `0.0` is used in the first course addition | TP4, TP5, TP6 |
| `totalCredits` | `7 -> 4 -> 5 -> 7` | Updated credits carry over into the next loop pass | TP6 |
| `totalCredits` | `7 -> 4 -> 8 -> 10` | Final credits pass the `== 0.0` check and divide the sum | TP5, TP6 |

**Coverage Summary:** Every reachable variable definition, use, and def-use path is covered by TP1–TP6.

---

## 3. Boundary Value Analysis (BVA)
Boundary testing checks values right at, just below, and just above each allowed limit, along with a normal middle value. Specifically, it uses Robust BVA (testing `min-`, `min`, `min+`, `nom`, `max-`, `max`, `max+`) plus grade-band cutoffs.

### `CourseRecord` — Credit Weight (Allowed: `0.5` to `6.0`, step `0.1`)
**Test File:** `CourseRecordTest.java`

| Boundary Type | Test Value | Expected Result |
| :--- | :---: | :--- |
| Just below minimum (invalid) | `0.4` | Throws `IllegalArgumentException` |
| Minimum | `0.5` | Accepted (`0.5`) |
| Just above minimum | `0.6` | Accepted (`0.6`) |
| Normal middle value | `3.0` | Accepted (`3.0`) |
| Just below maximum | `5.9` | Accepted (`5.9`) |
| Maximum | `6.0` | Accepted (`6.0`) |
| Just above maximum (invalid) | `6.1` | Throws `IllegalArgumentException` |

### `GradingPolicy` — Percentage Marks (Allowed: `0.00` to `100.00`, step `0.01`)
**Test File:** `GradingPolicyTest.java`

| Cutoff Tested | Test Values | Expected Grade Points / Result |
| :--- | :--- | :--- |
| Minimum mark (`0.00`) | `-0.01`, `0.00`, `0.01` | Exception, `0.0`, `0.0` |
| F to D cutoff (`50.00`) | `49.99`, `50.00`, `50.01` | `0.0`, `1.0`, `1.0` |
| D to C cutoff (`60.00`) | `59.99`, `60.00`, `60.01` | `1.0`, `2.0`, `2.0` |
| C to B cutoff (`70.00`) | `69.99`, `70.00`, `70.01` | `2.0`, `3.0`, `3.0` |
| B to A cutoff (`80.00`) | `79.99`, `80.00`, `80.01` | `3.0`, `4.0`, `4.0` |
| Maximum mark (`100.00`) | `99.99`, `100.00`, `100.01` | `4.0`, `4.0`, Exception |

### `Term` course indices
**Test file:** `TermTest.java`

The tests use two courses for the valid boundaries so the first and last indices are distinct.

| Index | `replaceCourse` expected result | `removeCourse` expected result |
| :---: | :--- | :--- |
| `-1` | Throws `IndexOutOfBoundsException` | Throws `IndexOutOfBoundsException` |
| `0` | Replaces the first course | Removes the first course |
| `size - 1` | Replaces the last course | Removes the last course |
| `size` | Throws `IndexOutOfBoundsException` | Throws `IndexOutOfBoundsException` |

All eight boundary tests passed.

---

## 4. Equivalence Class Testing (ECT)
Equivalence class testing groups inputs that should behave the same way and picks one typical value from each valid and invalid group.

| Class & Input | Group ID | Input Group | Sample Value | Expected Result |
| :--- | :---: | :--- | :---: | :--- |
| `CourseRecord` (code) | EC1 (Valid) | Non-blank course code | `"ENSE 375"` | Stored (spaces trimmed) |
| `CourseRecord` (code) | EC2 (Invalid) | `null`, empty, or spaces only | `""`, `"   "` | Throws `IllegalArgumentException` |
| `CourseRecord` (credits) | EC3 (Valid) | Normal credit in `0.5`–`6.0` | `3.0` | Accepted |
| `CourseRecord` (credits) | EC4 (Invalid) | Out of range or `NaN`/Infinity | `-3.0`, `NaN` | Throws `IllegalArgumentException` |
| `GradingPolicy` (mark) | EC5–EC9 (Valid) | F (`<50`), D (`50–59`), C (`60–69`), B (`70–79`), A (`80–100`) | `25`, `55`, `65`, `75`, `90` | `0.0`, `1.0`, `2.0`, `3.0`, `4.0` |
| `GradingPolicy` (mark) | EC10 (Invalid) | Below `0`, above `100`, or `NaN`/Infinity | `-25.0`, `150.0`, `NaN` | Throws `IllegalArgumentException` |
| `GPACalculator` (list) | EC11 (Valid) | Empty list | `[]` | Returns empty (`GPA unavailable`) |
| `GPACalculator` (list) | EC12 (Valid) | Single course | 1 course | Exact grade point of that course |
| `GPACalculator` (list) | EC13 (Valid) | Multiple courses (mixed credits) | 3 courses | Weighted GPA |
| `Transcript.getTerms()` | EC14 (Valid) | Zero terms | New transcript | Returns an empty list |
| `Transcript.getTerms()` | EC15 (Valid) | One term | `FALL-2026` | Returns that term |
| `Transcript.getTerms()` | EC16 (Valid) | Multiple terms added in chronological order | `WINTER-2026`, `FALL-2026` | Returns them in the order they were added |
| `Transcript.addTerm()` | EC17 (Invalid) | Duplicate ID after trimming | `"  FALL-2026  "` after `"FALL-2026"` | Throws `IllegalArgumentException` |
| `Transcript.addTerm()` | EC18 (Invalid) | Null or blank ID or name | `null`, `"   "` | Throws `IllegalArgumentException` |
| `Transcript.getTerm()` | EC19 (Valid) | Existing ID with surrounding spaces | `"  FALL-2026  "` | Returns the stored term |
| `Transcript.getTerm()` | EC20 (Invalid) | ID has no matching term | `WINTER-2027` | Throws `IllegalArgumentException` |
| `Transcript.getAllCourses()` | EC21 (Valid) | Zero terms | New transcript | Returns an empty list |
| `Transcript.getAllCourses()` | EC22 (Valid) | Multiple terms, including an empty term | Two courses in winter, none in spring, one in fall | Returns all three courses in term and course order |
| `Transcript` list getters | EC23 (Invalid) | Caller attempts to remove an item from a returned list | `remove(0)` on either returned list | Throws `UnsupportedOperationException` |
| `AnalysisResult` (GPAs & summary) | EC24 (Valid) | Both term and cumulative GPAs available | Term `4.00`, Cumul. `3.50`, `GOOD_STANDING` | Preserves values and formats both GPAs to 2 decimals |
| `AnalysisResult` (GPAs & summary) | EC25 (Valid) | Empty term or cumulative GPA | Empty `OptionalDouble`, `STANDING_UNAVAILABLE` | Displays `GPA unavailable` instead of `0.00` |
| `AnalysisResult` (validation) | EC26 (Invalid) | Negative/non-finite credits or blank standing | Credits `-1.0` or `standing = ""` | Throws `IllegalArgumentException` |

All 14 cases in `TranscriptTest.java` and all 9 cases in `AnalysisResultTest.java` passed.

---

## 5. Decision Table Testing (DTT)
**Test file:** `StandingPolicyTest.java`

A GPA of **2.00** meets the threshold. The decision-table tests use **1.99**, **2.00**, and **2.01** to check the values immediately below, at, and above it. The table applies when both GPAs are available.

| Current standing | Term GPA meets threshold | Cumulative GPA meets threshold | Expected standing | Test term GPA | Test cumulative GPA |
| :--- | :---: | :---: | :--- | :---: | :---: |
| `GOOD_STANDING` | Yes | Yes | `GOOD_STANDING` | 2.00 | 2.00 |
| `GOOD_STANDING` | Yes | No | `ACADEMIC_PROBATION` | 2.01 | 1.99 |
| `GOOD_STANDING` | No | Yes | `ACADEMIC_PROBATION` | 1.99 | 2.01 |
| `GOOD_STANDING` | No | No | `ACADEMIC_PROBATION` | 1.99 | 1.99 |
| `ACADEMIC_PROBATION` | Yes | Yes | `GOOD_STANDING` | 2.00 | 2.01 |
| `ACADEMIC_PROBATION` | Yes | No | `ACADEMIC_PROBATION` | 2.01 | 1.99 |
| `ACADEMIC_PROBATION` | No | Either | `ACADEMIC_SUSPENSION` | 1.99 | 2.01 |
| `ACADEMIC_SUSPENSION` | Either | Either | `ACADEMIC_SUSPENSION` | 2.01 | 2.01 |

All eight decision-table tests passed. Separate tests verified that a missing term GPA or cumulative GPA returns `STANDING_UNAVAILABLE` in both `evaluateNextStanding()` and `evaluate()`.

---

## 6. State Transition Testing
### `Term` course-list lifecycle
**Test:** `TermTest.GetCourses_CourseListLifecycle_ReturnsEachState`

| Operation | Expected state | Expected contents |
| :--- | :--- | :--- |
| Create a term | Empty | No courses |
| Add a course | Populated | Original course record |
| Replace the course at index `0` | Edited | Replacement course record |
| Remove the course at index `0` | Empty | No courses |

The lifecycle test passed. It compared the course-list snapshots from all four states in order.

### `StandingPolicy` across terms
**Test file:** `StandingPolicyTest.java`

The policy starts in `GOOD_STANDING` and uses each graded term's GPA and the cumulative GPA through that term to decide the next standing.

| Scenario | Term GPAs in order | Standing path | Verified result |
| :--- | :--- | :--- | :--- |
| Recovery from probation | 1.00, 4.00 | Good standing → probation → good standing | Probation after the first term and good standing after the second |
| Suspension persists after improvement | 1.00, 1.00, 4.00 | Good standing → probation → suspension → suspension | Suspension after the third term, even though the final cumulative GPA is 2.00 |
| Empty historical term preserves probation | 1.00, empty, 1.00 | Good standing → probation → probation → suspension | Suspension after the final low-GPA term |

All three history tests passed.

---

## 7. Integration Testing
**Test file:** `AnalyzerIntegrationTest.java`

The integration tests use the real `AnalyzerController` and model classes. They check that course changes are reflected in GPA calculations, invalid edits are rejected, and analysis combines records across terms correctly.

| ID | Scenario | Expected result | Actual result |
| :---: | :--- | :--- | :--- |
| IT1 | Add `ENSE375` with a mark of `85` and `3` credits to `FALL`, then analyze it | Term GPA is `4.00` | Term GPA was `4.00` |
| IT2 | Change the course mark from `85` to `65`, then analyze again | Term GPA is `2.00` | Term GPA was `2.00` |
| IT3 | Remove the only course in `FALL`, then analyze it | Term GPA is empty | An empty term GPA was returned |
| IT4 | Attempt to change the mark from `85` to `101`, then analyze again | Original term GPA remains `4.00` | Term GPA remained `4.00` |
| IT5 | Attempt to edit a course with a mark of `101` | Throws `IllegalArgumentException` | `IllegalArgumentException` was thrown |
| IT6 | Analyze `FALL` with no courses | Standing is `STANDING_UNAVAILABLE` | `STANDING_UNAVAILABLE` was returned |
| IT7 | Analyze two terms containing an `85` worth `3` credits and a `65` worth `1` credit | Cumulative GPA is `(4.00 × 3 + 2.00 × 1) / 4 = 3.50` | Cumulative GPA was `3.50` |
| IT8 | Analyze the same two terms and check the combined credits | Cumulative credit total is `4.0` | Cumulative credit total was `4.0` |
| IT9 | Analyze the same term twice | Each call returns a distinct `AnalysisResult` object | The two calls returned distinct objects |

All nine integration tests passed.

---

## 8. Use Case Testing
**Test file:** `AnalyzerUseCaseTest.java`

The use-case tests run the console menu with a real `AnalyzerController`. Each test supplies simulated keyboard input through a `ByteArrayInputStream` and captures the console output through a `ByteArrayOutputStream`. The tests check the displayed output or the resulting controller state, depending on the scenario.

| ID | Objective | Preconditions | Steps | Expected Result | Actual Result | Pass/Fail |
| :---: | :--- | :--- | :--- | :--- | :--- | :---: |
| UC1 | Add and analyze a course through the menu | New controller with no terms | Add `FALL`, add `ENSE375` with a mark of `85` and `3` credits, then analyze `FALL` | Console output contains `4.00` | Console output contained `4.00` | Pass |
| UC2 | Edit a course through the menu | `FALL` contains `ENSE375` with a mark of `85` and `3` credits | Edit course index `0` to a mark of `65`, then check the term GPA through the controller | Term GPA is `2.00` | Controller returned a term GPA of `2.00` | Pass |
| UC3 | Remove the last course and analyze the term | `FALL` contains one course | Remove course index `0`, then analyze `FALL` | Console output contains `GPA unavailable` | Console output contained `GPA unavailable` | Pass |
| UC4 | Handle a nonnumeric mark | `FALL` exists | Start adding `STAT251` and enter `abc` for the mark | Console prints `Error: Mark must be a number.` | Console printed the expected message | Pass |
| UC5 | Continue using the menu after an invalid mark | `FALL` contains `ENSE375` with a mark of `85` and `3` credits | Attempt to add `STAT251` with a mark of `101` and `3` credits, then analyze `FALL` | The next analysis runs and the output contains `4.00` | The next analysis ran and the output contained `4.00` | Pass |
| UC6 | Handle a request to analyze a missing term | New controller with no terms | Choose Analyze Term and enter `MISSING` | Console output contains `Error:` | Console output contained `Error:` | Pass |

All six use-case tests passed. The full JUnit suite passed all 146 tests (0 failures, 0 errors, 0 skipped) across all 9 test classes on the merged `main` branch.
