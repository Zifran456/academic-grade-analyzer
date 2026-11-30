package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TermTest {

    @Test
    void GetId_PaddedId_ReturnsTrimmedId() {
        Term term = new Term("  FALL-2026  ", "Fall 2026");

        assertEquals("FALL-2026", term.getId());
    }
}
