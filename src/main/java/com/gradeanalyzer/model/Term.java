package com.gradeanalyzer.model;

/** Represents an academic term. */
public class Term {

    private final String id;

    /** Creates an academic term with the supplied identifier and name. */
    public Term(String id, String name) {
        this.id = id.trim();
    }

    /** Returns the term identifier. */
    public String getId() {
        return id;
    }
}
