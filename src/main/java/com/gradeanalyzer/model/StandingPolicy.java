package com.gradeanalyzer.model;

import java.util.OptionalDouble;

/** Evaluates a student's academic standing. */
public class StandingPolicy {

    /** The student meets the requirements for good standing. */
    public static final String GOOD_STANDING = "GOOD_STANDING";

    /** The student is on academic probation. */
    public static final String ACADEMIC_PROBATION = "ACADEMIC_PROBATION";

    /** The student is on academic suspension. */
    public static final String ACADEMIC_SUSPENSION = "ACADEMIC_SUSPENSION";

    private final StandingRules rules = new StandingRules();

    /** Returns the standing after applying the rules to the supplied GPAs. */
    public String evaluateNextStanding(String currentStanding, OptionalDouble termGPA,
                                       OptionalDouble cumulativeGPA) {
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
}
