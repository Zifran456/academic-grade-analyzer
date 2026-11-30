package com.gradeanalyzer.model;

import java.util.OptionalDouble;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AnalysisResultTest {

    @Test
    void preservesGpasCreditsAndStanding() {
        AnalysisResult result = new AnalysisResult(
            OptionalDouble.of(3.50), OptionalDouble.of(3.25),
            12, 30, "GOOD_STANDING"
        );

        assertAll(
            () -> assertEquals(OptionalDouble.of(3.50), result.getTermGPA()),
            () -> assertEquals(OptionalDouble.of(3.25), result.getCumulativeGPA()),
            () -> assertEquals(12.0, result.getTermCredits()),
            () -> assertEquals(30.0, result.getCumulativeCredits()),
            () -> assertEquals("GOOD_STANDING", result.getStanding())
        );
    }

    @Test
    void distinguishesUnavailableGpaFromARealZero() {
        AnalysisResult result = new AnalysisResult(
            OptionalDouble.empty(), OptionalDouble.of(0.0),
            0, 3, "UNAVAILABLE"
        );

        assertAll(
            () -> assertEquals(OptionalDouble.empty(), result.getTermGPA()),
            () -> assertEquals(OptionalDouble.of(0.0), result.getCumulativeGPA())
        );
    }
}