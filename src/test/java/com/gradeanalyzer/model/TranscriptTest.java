package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TranscriptTest {

    @Test
    void GetTerms_NewTranscript_ReturnsEmptyList() {
        Transcript transcript = new Transcript();

        assertEquals(List.of(), transcript.getTerms());
    }

    @Test
    void AddTerm_ValidTerm_StoresTerm() {
        Transcript transcript = new Transcript();

        transcript.addTerm("FALL-2026", "Fall 2026");

        assertEquals(List.of("FALL-2026"), transcript.getTerms().stream().map(Term::getId).toList());
    }

    @Test
    void GetTerms_MultipleTerms_ReturnsTermsInAddedOrder() {
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.addTerm("FALL-2026", "Fall 2026");

        assertEquals(
            List.of("WINTER-2026", "FALL-2026"),
            transcript.getTerms().stream().map(Term::getId).toList()
        );
    }
}
