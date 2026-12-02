package com.gradeanalyzer.model;

import java.util.OptionalDouble;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnalysisResultTest {

    private final AnalysisResult completeResult = new AnalysisResult(
        OptionalDouble.of(3.50), OptionalDouble.of(3.25),
        12, 30, "GOOD_STANDING"
    );

    private final AnalysisResult emptyTermResult = new AnalysisResult(
        OptionalDouble.empty(), OptionalDouble.of(0.0),
        0, 3, "STANDING_UNAVAILABLE"
    );

    @Test
    void getTermGPA_availableGpa_returnsStoredValue() {
        assertEquals(OptionalDouble.of(3.50), completeResult.getTermGPA());
    }

    @Test
    void getCumulativeGPA_availableGpa_returnsStoredValue() {
        assertEquals(OptionalDouble.of(3.25), completeResult.getCumulativeGPA());
    }

    @Test
    void getTermCredits_creditsProvided_returnsTermTotal() {
        assertEquals(12.0, completeResult.getTermCredits());
    }

    @Test
    void getCumulativeCredits_creditsProvided_returnsCumulativeTotal() {
        assertEquals(30.0, completeResult.getCumulativeCredits());
    }

    @Test
    void getStanding_standingProvided_returnsStoredStanding() {
        assertEquals("GOOD_STANDING", completeResult.getStanding());
    }

    @Test
    void getTermGPA_unavailableGpa_returnsEmpty() {
        assertEquals(OptionalDouble.empty(), emptyTermResult.getTermGPA());
    }

    @Test
    void getCumulativeGPA_zeroGpa_returnsPresentZero() {
        assertEquals(OptionalDouble.of(0.0), emptyTermResult.getCumulativeGPA());
    }

    @Test
    void getSummary_gpaNeedsRounding_displaysTwoDecimalPlaces() {
        AnalysisResult result = new AnalysisResult(
            OptionalDouble.of(3.375), OptionalDouble.of(4.0),
            3, 6, "GOOD_STANDING"
        );

        assertTrue(result.getSummary().contains("Term GPA: 3.38"));
    }

    @Test
    void getSummary_emptyTermGpa_displaysGpaUnavailable() {
        assertTrue(emptyTermResult.getSummary().contains("Term GPA: GPA unavailable"));
    }
}