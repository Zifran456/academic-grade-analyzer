package com.gradeanalyzer.model;

/** Holds the GPA threshold used to determine academic standing. */
public final class StandingRules {

    private final double minGoodStandingGpa;

    /** Creates rules with a minimum GPA of 2.00 for good standing. */
    public StandingRules() {
        this(2.00);
    }

    /** Creates rules with the supplied minimum GPA for good standing. */
    public StandingRules(double minGoodStandingGpa) {
        this.minGoodStandingGpa = minGoodStandingGpa;
    }

    /** Returns the minimum GPA for good standing. */
    public double getMinGoodStandingGpa() {
        return minGoodStandingGpa;
    }
}
