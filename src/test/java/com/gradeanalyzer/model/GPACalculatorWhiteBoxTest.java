package com.gradeanalyzer.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.*;

/**
 * White-box and black-box tests for {@link GPACalculator#calculate(List, GradingPolicy)}.
 *
 * <p>Covers Control Flow Graph (CFG) Node, Edge, and Prime Path coverage as well as
 * Data Flow (DU-pair) coverage for weightedPointsSum, totalCredits, gradePoint, and credits.</p>
 */
class GPACalculatorWhiteBoxTest {

    private GPACalculator calculator;
    private GradingPolicy policy;

    @BeforeEach
    void setUp() {
        calculator = new GPACalculator();
        policy = new GradingPolicy();
    }

    // Path [1, 2]: Null courses list guard
    @Test
    void Calculate_NullCoursesList_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(null, policy));
    }

    // Path [1, 2]: Null grading policy guard
    @Test
    void Calculate_NullGradingPolicy_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(List.of(), null));
    }

    // Path [1, 3, 4, 8, 9]: Zero loop iterations (empty list -> GPA unavailable, no divide-by-zero)
    // DU-Path: totalCredits def(3) -> p-use(8,9)
    @Test
    void Calculate_EmptyCourseList_ReturnsEmptyOptional() {
        OptionalDouble result = calculator.calculate(List.of(), policy);
        assertTrue(result.isEmpty());
    }

    // Path [1, 3, 4, 5, 6]: Null element inside courses list
    @Test
    void Calculate_ListContainingNullCourse_ThrowsIllegalArgumentException() {
        List<CourseRecord> coursesWithNull = Arrays.asList((CourseRecord) null);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(coursesWithNull, policy));
    }

    // Path [1, 3, 4, 5, 7, 4, 8, 10]: Single loop iteration
    // DU-Paths: weightedPointsSum def(3)->use(7)->def(7)->use(10); totalCredits def(3)->use(7)->def(7)->p-use(8,10)->use(10)
    @Test
    void Calculate_SingleCourse_ReturnsExactGradePoint() {
        List<CourseRecord> courses = List.of(new CourseRecord("ENSE 375", 85.0, 3.0));
        OptionalDouble result = calculator.calculate(courses, policy);
        assertEquals(4.0, result.orElseThrow(), 1e-9);
    }

    // Path [1, 3, 4, 5, 7, 4, 5, 7, 4, 5, 7, 4, 8, 10]: Multiple loop iterations with unequal credits
    // Covers loop-back prime paths [4, 5, 7, 4], [5, 7, 4, 5], [7, 4, 5, 7] and loop-carried DU-pairs
    // Hand calculation: (4.0*3.0 + 2.0*1.5 + 1.0*4.5) / (3.0 + 1.5 + 4.5) = 19.5 / 9.0 = 2.1666666667
    @Test
    void Calculate_MultipleCoursesWithUnequalCredits_ReturnsWeightedAverage() {
        List<CourseRecord> courses = List.of(
            new CourseRecord("ENSE 375", 85.0, 3.0), // 4.0 * 3.0 = 12.0
            new CourseRecord("ENGG 100", 65.0, 1.5), // 2.0 * 1.5 =  3.0
            new CourseRecord("MATH 110", 55.0, 4.5)  // 1.0 * 4.5 =  4.5
        );
        OptionalDouble result = calculator.calculate(courses, policy);
        assertEquals(19.5 / 9.0, result.orElseThrow(), 1e-9);
    }

    // Exception propagated from GradingPolicy inside loop body (Node 7)
    @Test
    void Calculate_CourseWithOutOfRangeMark_ThrowsIllegalArgumentException() {
        List<CourseRecord> courses = List.of(new CourseRecord("ENSE 375", 105.0, 3.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(courses, policy));
    }

    @Test
    void RoundGpa_HalfwayValue_RoundsHalfUp() {
        assertEquals(2.17, GPACalculator.roundGpa(2.165), 1e-9);
    }

    @Test
    void RoundGpa_BelowHalfwayValue_RoundsDown() {
        assertEquals(2.16, GPACalculator.roundGpa(2.164), 1e-9);
    }

    @Test
    void RoundGpa_NonFiniteValue_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> GPACalculator.roundGpa(Double.NaN));
    }

    // Path [1, 3, 4, 5, 7, 4, 5, 6]: Valid course followed by null element (tours prime path [7, 4, 5, 6])
    @Test
    void Calculate_ValidCourseFollowedByNullCourse_ThrowsIllegalArgumentException() {
        List<CourseRecord> courses = Arrays.asList(
            new CourseRecord("ENSE 375", 85.0, 3.0),
            null
        );
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(courses, policy));
    }
}