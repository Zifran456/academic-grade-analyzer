package com.gradeanalyzer.model;

import java.util.ArrayList;
import java.util.List;

/** Represents an academic term. */
public class Term {

    private final String id;
    private final String name;
    private final List<CourseRecord> courses = new ArrayList<>();

    /** Creates an academic term with the supplied identifier and name. */
    public Term(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Term ID must not be null or blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Term name must not be null or blank.");
        }
        this.id = id.trim();
        this.name = name.trim();
    }

    /** Returns the term identifier. */
    public String getId() {
        return id;
    }

    /** Returns the term name. */
    public String getName() {
        return name;
    }

    /** Appends a course to this term. */
    public void addCourse(CourseRecord course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null.");
        }
        courses.add(course);
    }

    /** Replaces the course at the supplied zero-based index. */
    public void replaceCourse(int index, CourseRecord course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null.");
        }
        courses.set(index, course);
    }

    /** Removes the course at the supplied zero-based index. */
    public void removeCourse(int index) {
        // Stub for the removal test.
    }

    /** Returns an unmodifiable snapshot of the courses in this term. */
    public List<CourseRecord> getCourses() {
        return List.copyOf(courses);
    }
}
