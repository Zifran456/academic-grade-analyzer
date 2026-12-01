package com.gradeanalyzer.model;

import java.util.ArrayList;
import java.util.List;

/** Represents a student's academic terms. */
public class Transcript {

    private final List<Term> terms = new ArrayList<>();

    /** Adds a term with the supplied ID and name. */
    public void addTerm(String id, String name) {
        // Stub for the add-term test.
    }

    /** Returns an unmodifiable snapshot of the terms in this transcript. */
    public List<Term> getTerms() {
        return List.copyOf(terms);
    }
}
