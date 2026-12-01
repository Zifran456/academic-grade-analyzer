package com.gradeanalyzer.controller;

import com.gradeanalyzer.model.AnalysisResult;
import com.gradeanalyzer.model.CourseRecord;
import com.gradeanalyzer.model.GPACalculator;
import com.gradeanalyzer.model.GradingPolicy;
import com.gradeanalyzer.model.StandingPolicy;
import com.gradeanalyzer.model.Term;
import com.gradeanalyzer.model.Transcript;
import java.util.List;
import java.util.OptionalDouble;

/** Coordinates changes to academic records and requests for analysis. */
public final class AnalyzerController {

    private final Transcript transcript;
    private final GPACalculator calculator;
    private final GradingPolicy gradingPolicy;
    private final StandingPolicy standingPolicy;

    /** Creates a controller with default model components. */
    public AnalyzerController() {
        this(new Transcript(), new GPACalculator(), new GradingPolicy(),
            new StandingPolicy());
    }

    /** Creates a controller with supplied model components. */
    public AnalyzerController(Transcript transcript, GPACalculator calculator,
                              GradingPolicy gradingPolicy, StandingPolicy standingPolicy) {
        if (transcript == null || calculator == null
                || gradingPolicy == null || standingPolicy == null) {
            throw new IllegalArgumentException("Controller components must not be null.");
        }

        this.transcript = transcript;
        this.calculator = calculator;
        this.gradingPolicy = gradingPolicy;
        this.standingPolicy = standingPolicy;
    }

    /** Adds an academic term to the transcript. */
    public void addTerm(String id, String name) {
        transcript.addTerm(id, name);
    }

    /** Validates and adds a course to the requested term. */
    public void addCourse(String termId, String code, double mark, double credits) {
        gradingPolicy.validateMark(mark);
        CourseRecord course = new CourseRecord(code, mark, credits);
        transcript.getTerm(termId).addCourse(course);
    }

    /** Validates a replacement course before changing the stored record. */
    public void editCourse(String termId, int index, String code, double mark, double credits) {
        gradingPolicy.validateMark(mark);
        CourseRecord replacement = new CourseRecord(code, mark, credits);
        transcript.getTerm(termId).replaceCourse(index, replacement);
    }

    /** Removes the course at the given zero-based index. */
    public void removeCourse(String termId, int index) {
        transcript.getTerm(termId).removeCourse(index);
    }

    /** Calculates a fresh analysis for the selected term and full transcript. */
    public AnalysisResult analyze(String termId) {
        Term term = transcript.getTerm(termId);
        List<CourseRecord> termCourses = term.getCourses();
        List<CourseRecord> allCourses = transcript.getAllCourses();

        OptionalDouble termGpa = calculator.calculate(termCourses, gradingPolicy);
        OptionalDouble cumulativeGpa = calculator.calculate(allCourses, gradingPolicy);
        String standing = standingPolicy.evaluate(termGpa, cumulativeGpa, transcript);

        return new AnalysisResult(termGpa, cumulativeGpa, totalCredits(termCourses),
            totalCredits(allCourses), standing);
    }

    private static double totalCredits(List<CourseRecord> courses) {
        return courses.stream().mapToDouble(CourseRecord::getCredits).sum();
    }
}