package com.gradeanalyzer.model;

import java.util.ArrayList;
import java.util.List;

/** Represents a student's academic terms. */
public class Transcript {

    private final List<Term> terms = new ArrayList<>();

    /** Adds a term with the supplied ID and name. */
    public void addTerm(String id, String name) {
        Term term = new Term(id, name);
        if (terms.stream().anyMatch(existing -> existing.getId().equals(term.getId()))) {
            throw new IllegalArgumentException("Duplicate term ID: " + term.getId());
        }
        terms.add(term);
    }

    /**
     * Finds a term by its trimmed ID.
     *
     * @throws IllegalArgumentException if the ID does not match a stored term
     */
    public Term getTerm(String id) {
        String termId = id == null ? null : id.trim();
        return terms.stream()
            .filter(term -> term.getId().equals(termId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown term ID: " + id));
    }

    /** Returns an unmodifiable snapshot of the terms in this transcript. */
    public List<Term> getTerms() {
        return List.copyOf(terms);
    }

    /** Returns an unmodifiable snapshot of the courses across all terms in term order. */
    public List<CourseRecord> getAllCourses() {
        List<CourseRecord> courses = new ArrayList<>();
        for (Term term : terms) {
            courses.addAll(term.getCourses());
        }
        return List.copyOf(courses);
    }
}
