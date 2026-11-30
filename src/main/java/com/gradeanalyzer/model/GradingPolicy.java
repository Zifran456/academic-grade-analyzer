package com.gradeanalyzer.model;

import java.util.List;

public class GradingPolicy {

    public GradingPolicy() {
        // Stub for TDD Red phase
    }

    public GradingPolicy(List<GradeBand> bands) {
        // Stub for TDD Red phase
    }

    public void validateMark(double mark) {
        // Stub for TDD Red phase
    }

    public double toGradePoint(double mark) {
        return -1.0;
    }

    public List<GradeBand> getBands() {
        return List.of();
    }
}