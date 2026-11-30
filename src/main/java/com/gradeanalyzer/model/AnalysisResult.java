package com.gradeanalyzer.model;

import java.util.OptionalDouble;

public final class AnalysisResult {

    public AnalysisResult(OptionalDouble termGPA, OptionalDouble cumulativeGPA,
                          double termCredits, double cumulativeCredits, String standing) {
    }

    public OptionalDouble getTermGPA() {
        return OptionalDouble.empty();
    }

    public OptionalDouble getCumulativeGPA() {
        return OptionalDouble.empty();
    }

    public double getTermCredits() {
        return 0.0;
    }

    public double getCumulativeCredits() {
        return 0.0;
    }

    public String getStanding() {
        return "";
    }
}