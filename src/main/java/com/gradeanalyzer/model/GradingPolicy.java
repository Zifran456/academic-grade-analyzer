package com.gradeanalyzer.model;

import java.util.List;

/**
 * Validates percentage marks against the configured grading scale and converts
 * them into 4.0-scale grade points using {@link GradeBand} definitions.
 */
public class GradingPolicy {

    public static final double MIN_MARK = 0.0;
    public static final double MAX_MARK = 100.0;

    private final List<GradeBand> bands;

    /**
     * Constructs a GradingPolicy using the default 5-band 4.0 GPA scale:
     * A (80-100 -> 4.0), B (70-79.99 -> 3.0), C (60-69.99 -> 2.0),
     * D (50-59.99 -> 1.0), F (0-49.99 -> 0.0).
     */
    public GradingPolicy() {
        this(List.of(
            new GradeBand("A", 80.0, 100.0, true, 4.0),
            new GradeBand("B", 70.0, 80.0, false, 3.0),
            new GradeBand("C", 60.0, 70.0, false, 2.0),
            new GradeBand("D", 50.0, 60.0, false, 1.0),
            new GradeBand("F", 0.0, 50.0, false, 0.0)
        ));
    }

    /**
     * Constructs a GradingPolicy with custom grade bands.
     *
     * @param bands non-null, non-empty list of grade bands
     * @throws IllegalArgumentException if bands is null or empty
     */
    public GradingPolicy(List<GradeBand> bands) {
        if (bands == null || bands.isEmpty()) {
            throw new IllegalArgumentException("Grading policy must contain at least one grade band.");
        }
        this.bands = List.copyOf(bands);
    }

    /**
     * Validates that a percentage mark is finite and within [0.0, 100.0].
     *
     * @param mark percentage mark to validate
     * @throws IllegalArgumentException if mark is non-finite or out of bounds
     */
    public void validateMark(double mark) {
        if (!Double.isFinite(mark) || mark < MIN_MARK || mark > MAX_MARK) {
            throw new IllegalArgumentException(
                "Mark must be a finite number between " + MIN_MARK + " and " + MAX_MARK + "."
            );
        }
    }

    /**
     * Converts a validated percentage mark to its corresponding grade point value.
     *
     * @param mark percentage mark in [0.0, 100.0]
     * @return grade point value defined by the matching {@link GradeBand}
     * @throws IllegalArgumentException if mark is invalid or matches no configured band
     */
    public double toGradePoint(double mark) {
        validateMark(mark);
        for (GradeBand band : bands) {
            if (band.contains(mark)) {
                return band.getGradePoint();
            }
        }
        throw new IllegalArgumentException("No grade band configured for mark: " + mark);
    }

    /**
     * Returns an unmodifiable view of the configured grade bands.
     *
     * @return list of grade bands
     */
    public List<GradeBand> getBands() {
        return bands;
    }
}