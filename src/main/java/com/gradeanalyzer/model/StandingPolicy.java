package com.gradeanalyzer.model;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/** Evaluates a student's academic standing. */
public class StandingPolicy {

    /** The student meets the requirements for good standing. */
    public static final String GOOD_STANDING = "GOOD_STANDING";

    /** The student is on academic probation. */
    public static final String ACADEMIC_PROBATION = "ACADEMIC_PROBATION";

    /** The student is on academic suspension. */
    public static final String ACADEMIC_SUSPENSION = "ACADEMIC_SUSPENSION";

    /** A standing cannot be evaluated because a required GPA is missing. */
    public static final String STANDING_UNAVAILABLE = "STANDING_UNAVAILABLE";

    private final StandingRules rules = new StandingRules();
    private final GPACalculator calculator = new GPACalculator();
    private final GradingPolicy gradingPolicy = new GradingPolicy();

    /** Creates a policy with the default rules and grading scale. */
    public StandingPolicy() {
    }

    /** Returns the standing after applying the rules to the supplied GPAs. */
    public String evaluateNextStanding(String currentStanding, OptionalDouble termGPA,
                                       OptionalDouble cumulativeGPA) {
        if (termGPA.isEmpty() || cumulativeGPA.isEmpty()) {
            return STANDING_UNAVAILABLE;
        }
        double threshold = rules.getMinGoodStandingGpa();
        if (GOOD_STANDING.equals(currentStanding)) {
            boolean meetsBothThresholds = termGPA.getAsDouble() >= threshold
                && cumulativeGPA.getAsDouble() >= threshold;
            return meetsBothThresholds ? GOOD_STANDING : ACADEMIC_PROBATION;
        }
        if (ACADEMIC_PROBATION.equals(currentStanding)) {
            if (termGPA.getAsDouble() >= threshold) {
                return cumulativeGPA.getAsDouble() >= threshold ? GOOD_STANDING : ACADEMIC_PROBATION;
            }
            return ACADEMIC_SUSPENSION;
        }
        if (ACADEMIC_SUSPENSION.equals(currentStanding)) {
            return ACADEMIC_SUSPENSION;
        }
        throw new IllegalArgumentException("Unknown current standing: " + currentStanding);
    }

    /**
     * Replays the transcript in term order when both requested GPAs are available.
     * A term with no courses leaves the previous standing in effect.
     */
    public String evaluate(OptionalDouble termGPA, OptionalDouble cumulativeGPA, Transcript transcript) {
        if (termGPA.isEmpty() || cumulativeGPA.isEmpty()) {
            return STANDING_UNAVAILABLE;
        }

        String standing = GOOD_STANDING;
        List<CourseRecord> cumulativeCourses = new ArrayList<>();
        for (Term term : transcript.getTerms()) {
            List<CourseRecord> termCourses = term.getCourses();
            if (termCourses.isEmpty()) {
                continue;
            }
            cumulativeCourses.addAll(termCourses);
            standing = evaluateNextStanding(
                standing,
                calculator.calculate(termCourses, gradingPolicy),
                calculator.calculate(cumulativeCourses, gradingPolicy)
            );
        }
        return standing;
    }
}
