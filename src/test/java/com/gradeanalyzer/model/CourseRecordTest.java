package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CourseRecordTest {

    @Test
    void Constructor_ValidInputsWithWhitespaceCode_TrimsCourseCode() {
        CourseRecord record = new CourseRecord("  ENSE 375  ", 85.0, 3.0);
        assertEquals("ENSE 375", record.getCode());
    }

    @Test
    void Constructor_ValidNominalInputs_StoresMark() {
        CourseRecord record = new CourseRecord("ENSE 375", 75.0, 3.0);
        assertEquals(75.0, record.getMark(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.5, 0.6, 3.0, 5.9, 6.0})
    void Constructor_ValidCreditBoundaryValues_StoresCredits(double validCredits) {
        CourseRecord record = new CourseRecord("ENSE 375", 75.0, validCredits);
        assertEquals(validCredits, record.getCredits(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.4, 6.1, 0.0, -3.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void Constructor_InvalidCredits_ThrowsIllegalArgumentException(double invalidCredits) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CourseRecord("ENSE 375", 75.0, invalidCredits)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t\n"})
    void Constructor_BlankOrNullCode_ThrowsIllegalArgumentException(String invalidCode) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CourseRecord(invalidCode, 75.0, 3.0)
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void Constructor_NonFiniteMark_ThrowsIllegalArgumentException(double nonFiniteMark) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CourseRecord("ENSE 375", nonFiniteMark, 3.0)
        );
    }
}