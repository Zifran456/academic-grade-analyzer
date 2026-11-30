package com.gradeanalyzer.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradingPolicyTest {

    private GradingPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new GradingPolicy();
    }

    // BVA: Valid domain boundaries (0.00, 0.01, 75.00, 99.99, 100.00)
    @ParameterizedTest
    @ValueSource(doubles = {0.00, 0.01, 75.00, 99.99, 100.00})
    void ValidateMark_ValidDomainBoundaries_DoesNotThrow(double validMark) {
        assertDoesNotThrow(() -> policy.validateMark(validMark));
    }

    // BVA & ECT: Invalid marks (-0.01, 100.01, interior invalids, non-finite)
    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 100.01, -25.0, 150.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void ValidateMark_InvalidMarks_ThrowsIllegalArgumentException(double invalidMark) {
        assertThrows(IllegalArgumentException.class, () -> policy.validateMark(invalidMark));
    }

    // BVA: Every grade band cutoff (below, at, and above each threshold)
    @ParameterizedTest
    @CsvSource({
        "0.00,   0.0",
        "0.01,   0.0",
        "49.99,  0.0",
        "50.00,  1.0",
        "50.01,  1.0",
        "59.99,  1.0",
        "60.00,  2.0",
        "60.01,  2.0",
        "69.99,  2.0",
        "70.00,  3.0",
        "70.01,  3.0",
        "79.99,  3.0",
        "80.00,  4.0",
        "80.01,  4.0",
        "99.99,  4.0",
        "100.00, 4.0"
    })
    void ToGradePoint_BandBoundaryMarks_ReturnsExpectedGradePoint(double mark, double expectedPoints) {
        assertEquals(expectedPoints, policy.toGradePoint(mark), 1e-9);
    }

    // ECT: Interior representative value for each of the 5 valid grade bands
    @ParameterizedTest
    @CsvSource({
        "25.0, 0.0",
        "55.0, 1.0",
        "65.0, 2.0",
        "75.0, 3.0",
        "90.0, 4.0"
    })
    void ToGradePoint_EquivalenceClassRepresentatives_ReturnsExpectedGradePoint(double mark, double expectedPoints) {
        assertEquals(expectedPoints, policy.toGradePoint(mark), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 100.01, Double.NaN})
    void ToGradePoint_InvalidMarks_ThrowsIllegalArgumentException(double invalidMark) {
        assertThrows(IllegalArgumentException.class, () -> policy.toGradePoint(invalidMark));
    }

    @Test
    void Constructor_EmptyBandList_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new GradingPolicy(List.of()));
    }
}