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
}
