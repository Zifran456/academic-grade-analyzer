package com.gradeanalyzer.model;

import java.util.Objects;
import java.util.OptionalDouble;

import java.util.Locale;

/** Stores the results of one academic analysis. */
public final class AnalysisResult {

    private final OptionalDouble termGPA;
    private final OptionalDouble cumulativeGPA;
    private final double termCredits;
    private final double cumulativeCredits;
    private final String standing;

    public AnalysisResult(OptionalDouble termGPA, OptionalDouble cumulativeGPA,
                          double termCredits, double cumulativeCredits, String standing) {
        this.termGPA = Objects.requireNonNull(termGPA, "termGPA");
        this.cumulativeGPA = Objects.requireNonNull(cumulativeGPA, "cumulativeGPA");
        this.termCredits = termCredits;
        this.cumulativeCredits = cumulativeCredits;
        this.standing = Objects.requireNonNull(standing, "standing");
    }

    public OptionalDouble getTermGPA() {
        return termGPA;
    }

    public OptionalDouble getCumulativeGPA() {
        return cumulativeGPA;
    }

    public double getTermCredits() {
        return termCredits;
    }

    public double getCumulativeCredits() {
        return cumulativeCredits;
    }

    public String getStanding() {
        return standing;
    }

    /** Returns a text summary of the analysis. */
    public String getSummary() {
        return "";
}
}