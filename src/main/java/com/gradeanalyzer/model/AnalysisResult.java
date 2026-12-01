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

    /** Returns a text summary of the GPAs, credit totals, and academic standing. */
    public String getSummary() {
        return String.format(Locale.ROOT,
            "Term GPA: %s%nCumulative GPA: %s%nTerm credits: %s%n"
                + "Cumulative credits: %s%nAcademic standing: %s",
            formatGpa(termGPA), formatGpa(cumulativeGPA),
            termCredits, cumulativeCredits, standing);
    }

    private static String formatGpa(OptionalDouble gpa) {
        if (gpa.isEmpty()) {
            return "GPA unavailable";
        }

        return String.format(Locale.ROOT, "%.2f",
            GPACalculator.roundGpa(gpa.getAsDouble()));
    }
}