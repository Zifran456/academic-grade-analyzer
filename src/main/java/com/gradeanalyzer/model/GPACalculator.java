package com.gradeanalyzer.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Computes credit-weighted GPA across a list of {@link CourseRecord} objects
 * using a supplied {@link GradingPolicy}.
 */
public class GPACalculator {

    /**
     * Calculates the credit-weighted GPA for the given courses.
     *
     * <p>Formula: sum(gradePoint * credits) / sum(credits).
     * Returns {@link OptionalDouble#empty()} when no courses are provided
     * instead of dividing by zero or fabricating a 0.0 GPA.</p>
     *
     * @param courses       non-null list of course records (elements must be non-null)
     * @param gradingPolicy non-null policy used to validate and convert marks
     * @return {@link OptionalDouble} containing the weighted GPA, or empty if no courses exist
     * @throws IllegalArgumentException if courses, gradingPolicy, or any course element is null
     */
    public OptionalDouble calculate(List<CourseRecord> courses, GradingPolicy gradingPolicy) {
        // Node 1: Validate method arguments
        if (courses == null || gradingPolicy == null) {
            // Node 2: Guard exception
            throw new IllegalArgumentException("Courses list and grading policy must not be null.");
        }

        // Node 3: Initialize accumulators
        double weightedPointsSum = 0.0;
        double totalCredits = 0.0;

        // Node 4: Loop header over courses
        for (CourseRecord course : courses) {
            // Node 5: Validate element
            if (course == null) {
                // Node 6: Null element exception
                throw new IllegalArgumentException("Course record must not be null.");
            }
            // Node 7: Convert mark and accumulate weighted points and credits
            double gradePoint = gradingPolicy.toGradePoint(course.getMark());
            double credits = course.getCredits();
            weightedPointsSum += gradePoint * credits;
            totalCredits += credits;
        }

        // Node 8: Prevent division by zero on empty course list
        if (totalCredits == 0.0) {
            // Node 9: GPA unavailable
            return OptionalDouble.empty();
        }

        // Node 10: Return unrounded weighted GPA in full double precision
        return OptionalDouble.of(weightedPointsSum / totalCredits);
    }

    /**
     * Rounds a GPA value to 2 decimal places using HALF_UP rounding
     * for display and reporting consistency.
     *
     * @param gpa finite GPA value
     * @return GPA rounded to 2 decimal places
     * @throws IllegalArgumentException if gpa is not finite
     */
    public static double roundGpa(double gpa) {
        if (!Double.isFinite(gpa)) {
            throw new IllegalArgumentException("GPA must be a finite number.");
        }
        return BigDecimal.valueOf(gpa)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
    }
}