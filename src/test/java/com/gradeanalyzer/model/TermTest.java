package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TermTest {

    @Test
    void GetId_PaddedId_ReturnsTrimmedId() {
        Term term = new Term("  FALL-2026  ", "Fall 2026");

        assertEquals("FALL-2026", term.getId());
    }

    @Test
    void GetName_PaddedName_ReturnsTrimmedName() {
        Term term = new Term("FALL-2026", "  Fall 2026  ");

        assertEquals("Fall 2026", term.getName());
    }

    @Test
    void Constructor_NullId_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term(null, "Fall 2026"));
    }

    @Test
    void Constructor_BlankId_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("   ", "Fall 2026"));
    }

    @Test
    void Constructor_NullName_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("FALL-2026", null));
    }

    @Test
    void Constructor_BlankName_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("FALL-2026", "   "));
    }
}
