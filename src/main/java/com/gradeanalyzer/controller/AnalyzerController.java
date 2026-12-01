package com.gradeanalyzer.controller;

import com.gradeanalyzer.model.AnalysisResult;
import com.gradeanalyzer.model.GPACalculator;
import com.gradeanalyzer.model.GradingPolicy;
import com.gradeanalyzer.model.StandingPolicy;
import com.gradeanalyzer.model.Transcript;
import java.util.OptionalDouble;

/** Coordinates the Grade Analyzer workflow. */
public final class AnalyzerController {

    /** Creates a controller with default components. */
    public AnalyzerController() {
        this(new Transcript(), new GPACalculator(), new GradingPolicy(),
            new StandingPolicy());
    }

    /** Creates a controller with supplied model components. */
    public AnalyzerController(Transcript transcript, GPACalculator calculator,
                              GradingPolicy gradingPolicy, StandingPolicy standingPolicy) {
    }

    /** Adds an academic term. */
    public void addTerm(String id, String name) {
    }

    /** Adds a course to a term. */
    public void addCourse(String termId, String code, double mark, double credits) {
    }

    /** Replaces a course within a term. */
    public void editCourse(String termId, int index, String code, double mark, double credits) {
    }

    /** Removes a course from a term. */
    public void removeCourse(String termId, int index) {
    }

    /** Returns an analysis of the requested term and transcript. */
    public AnalysisResult analyze(String termId) {
        return new AnalysisResult(OptionalDouble.empty(), OptionalDouble.empty(), 0, 0, "");
    }
}
