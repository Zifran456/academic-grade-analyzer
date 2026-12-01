package com.gradeanalyzer.model;

import java.util.OptionalDouble;

/** Evaluates a student's academic standing. */
public class StandingPolicy {

    /** The student meets the requirements for good standing. */
    public static final String GOOD_STANDING = "GOOD_STANDING";

    private final StandingRules rules = new StandingRules();

    /** Returns the standing after applying the rules to the supplied GPAs. */
    public String evaluateNextStanding(String currentStanding, OptionalDouble termGPA,
                                       OptionalDouble cumulativeGPA) {
        double threshold = rules.getMinGoodStandingGpa();
        if (GOOD_STANDING.equals(currentStanding)
                && termGPA.getAsDouble() >= threshold
                && cumulativeGPA.getAsDouble() >= threshold) {
            return GOOD_STANDING;
        }
        return null;
    }
}
