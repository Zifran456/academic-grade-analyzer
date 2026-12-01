package com.gradeanalyzer.view;

import com.gradeanalyzer.controller.AnalyzerController;
import com.gradeanalyzer.model.AnalysisResult;
import java.io.PrintStream;
import java.util.Scanner;

/** Provides the console interface for the Academic Grade Analyzer. */
public final class AnalyzerView {

    /** Creates the view with its controller, input, and output. */
    public AnalyzerView(AnalyzerController controller, Scanner in, PrintStream out) {
    }

    /** Runs the console menu. */
    public void start() {
    }

    /** Reads and submits a new course. */
    public void submitCourseInput() {
    }

    /** Requests and displays an analysis for the selected term. */
    public void requestAnalysis(String termId) {
    }

    /** Displays an analysis result. */
    public void displayResult(AnalysisResult result) {
    }

    /** Displays an error message. */
    public void displayError(String message) {
    }
}