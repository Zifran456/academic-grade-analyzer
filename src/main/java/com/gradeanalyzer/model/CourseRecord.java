package com.gradeanalyzer.model;

import java.util.Objects;

/**
 * Immutable record representing a single completed course with its code,
 * percentage mark, and credit weight.
 */
public final class CourseRecord {

    public static final double MIN_CREDITS = 0.5;
    public static final double MAX_CREDITS = 6.0;

    private final String code;
    private final double mark;
    private final double credits;

    /**
     * Creates a validated, immutable course record.
     *
     * @param code    non-null, non-blank course code (stored trimmed)
     * @param mark    finite numerical mark
     * @param credits finite credit weight in [0.5, 6.0]
     * @throws IllegalArgumentException if any argument violates validation rules
     */
    public CourseRecord(String code, double mark, double credits) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code must not be null or blank.");
        }
        if (!Double.isFinite(mark)) {
            throw new IllegalArgumentException("Course mark must be a finite number.");
        }
        if (!Double.isFinite(credits) || credits < MIN_CREDITS || credits > MAX_CREDITS) {
            throw new IllegalArgumentException(
                "Course credits must be between " + MIN_CREDITS + " and " + MAX_CREDITS + "."
            );
        }
        this.code = code.trim();
        this.mark = mark;
        this.credits = credits;
    }

    public String getCode() {
        return code;
    }

    public double getMark() {
        return mark;
    }

    public double getCredits() {
        return credits;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CourseRecord that)) {
            return false;
        }
        return Double.compare(that.mark, mark) == 0
            && Double.compare(that.credits, credits) == 0
            && code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, mark, credits);
    }

    @Override
    public String toString() {
        return String.format("%s (Mark: %.2f%%, Credits: %.1f)", code, mark, credits);
    }
}