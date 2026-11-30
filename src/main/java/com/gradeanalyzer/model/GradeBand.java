package com.gradeanalyzer.model;

/**
 * Immutable configuration value type representing a percentage range
 * and its corresponding grade point value on the grading scale.
 */
public final class GradeBand {

    private final String label;
    private final double minMark;
    private final double maxMark;
    private final boolean maxInclusive;
    private final double gradePoint;

    /**
     * Constructs a grade band.
     *
     * @param label        letter label (e.g., "A", "B", "F")
     * @param minMark      inclusive lower percentage bound
     * @param maxMark      upper percentage bound
     * @param maxInclusive true if maxMark is included in the band, false for exclusive upper bound
     * @param gradePoint   grade point value assigned to marks in this band
     * @throws IllegalArgumentException if any configuration value is invalid
     */
    public GradeBand(String label, double minMark, double maxMark, boolean maxInclusive, double gradePoint) {
        if (label == null || label.trim().isEmpty()) {
            throw new IllegalArgumentException("Grade band label must not be null or blank.");
        }
        if (!Double.isFinite(minMark) || !Double.isFinite(maxMark) || minMark > maxMark) {
            throw new IllegalArgumentException("Grade band mark bounds must be finite with minMark <= maxMark.");
        }
        if (!Double.isFinite(gradePoint) || gradePoint < 0.0) {
            throw new IllegalArgumentException("Grade point must be finite and non-negative.");
        }
        this.label = label.trim();
        this.minMark = minMark;
        this.maxMark = maxMark;
        this.maxInclusive = maxInclusive;
        this.gradePoint = gradePoint;
    }

    /**
     * Checks whether the given percentage mark falls within this grade band.
     *
     * @param mark percentage mark to test
     * @return true if mark is within this band's interval
     */
    public boolean contains(double mark) {
        if (maxInclusive) {
            return mark >= minMark && mark <= maxMark;
        }
        return mark >= minMark && mark < maxMark;
    }

    public String getLabel() {
        return label;
    }

    public double getMinMark() {
        return minMark;
    }

    public double getMaxMark() {
        return maxMark;
    }

    public boolean isMaxInclusive() {
        return maxInclusive;
    }

    public double getGradePoint() {
        return gradePoint;
    }
}