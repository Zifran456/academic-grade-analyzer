package com.gradeanalyzer.view;

import com.gradeanalyzer.controller.AnalyzerController;
import com.gradeanalyzer.model.AnalysisResult;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Provides the console interface for the Academic Grade Analyzer. */
public final class AnalyzerView {

    private final AnalyzerController controller;
    private final Scanner in;
    private final PrintStream out;

    /** Creates the view with its controller, input, and output. */
    public AnalyzerView(AnalyzerController controller, Scanner in, PrintStream out) {
        if (controller == null || in == null || out == null) {
            throw new IllegalArgumentException("Controller, input, and output are required.");
        }

        this.controller = controller;
        this.in = in;
        this.out = out;
    }

    /** Runs the menu until the user chooses Exit or input ends. */
    public void start() {
        while (true) {
            printMenu();
        if (!in.hasNextLine()) {
            return;
    }
    String choice = in.nextLine().trim();
    // Keep the try/catch and switch from above here.

            try {
                switch (choice) {
                    case "1" -> addTerm();
                    case "2" -> submitCourseInput();
                    case "3" -> editCourse();
                    case "4" -> removeCourse();
                    case "5" -> requestAnalysis(readLine("Term ID"));
                    case "6" -> {
                        out.println("Goodbye.");
                        return;
                    }
                    default -> displayError("Choose an option from 1 to 6.");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException exception) {
                displayError(exception.getMessage());
            } catch (NoSuchElementException exception) {
                displayError("Input ended before the request was complete.");
                return;
            }
        }
    }

    /** Reads and submits a new course. */
    public void submitCourseInput() {
        String termId = readLine("Term ID");
        String code = readLine("Course code");
        double mark = readNumber("Mark");
        double credits = readNumber("Credits");

        controller.addCourse(termId, code, mark, credits);
        out.println("Course added.");
    }

    /** Requests and displays an analysis for the selected term. */
    public void requestAnalysis(String termId) {
        displayResult(controller.analyze(termId));
    }

    /** Displays an analysis result. */
    public void displayResult(AnalysisResult result) {
        out.println(result.getSummary());
    }

    /** Displays an error message. */
    public void displayError(String message) {
        out.println("Error: " + message);
    }

    private void printMenu() {
        out.println("""
            Academic Grade Analyzer
            1. Add Term
            2. Add Course
            3. Edit Course
            4. Remove Course
            5. Analyze Term
            6. Exit
            """);
        out.print("Choose an option: ");
        out.flush();
    }

    private void addTerm() {
        String id = readLine("Term ID");
        String name = readLine("Term name");
        controller.addTerm(id, name);
        out.println("Term added.");
    }

    private void editCourse() {
        String termId = readLine("Term ID");
        int index = readCourseIndex();
        String code = readLine("New course code");
        double mark = readNumber("Mark");
        double credits = readNumber("Credits");

        controller.editCourse(termId, index, code, mark, credits);
        out.println("Course updated.");
    }

    private void removeCourse() {
        String termId = readLine("Term ID");
        int index = readCourseIndex();
        controller.removeCourse(termId, index);
        out.println("Course removed.");
    }

    private String readLine(String prompt) {
        out.print(prompt + ": ");
        out.flush();
        return in.nextLine().trim();
    }

    private double readNumber(String label) {
        try {
            return Double.parseDouble(readLine(label));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " must be a number.", exception);
        }
    }

    private int readCourseIndex() {
        try {
            return Integer.parseInt(readLine("Course index (first course is 0)"));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Course index must be a whole number.", exception);
        }
    }
}