package com.gradeanalyzer.view;

import com.gradeanalyzer.controller.AnalyzerController;
import com.gradeanalyzer.model.AnalysisResult;
import java.io.PrintStream;
import java.util.Objects;
import java.util.Scanner;

/**
 * Console-based View in the MVC architecture.
 * Collects user input, delegates all actions to AnalyzerController,
 * and displays formatted results or error messages.
 */
public class AnalyzerView {

    private final AnalyzerController controller;
    private final Scanner scanner;
    private final PrintStream out;

    public AnalyzerView(AnalyzerController controller) {
        this(controller, new Scanner(System.in), System.out);
    }

    public AnalyzerView(AnalyzerController controller, Scanner scanner, PrintStream out) {
        this.controller = Objects.requireNonNull(controller, "Controller must not be null.");
        this.scanner = Objects.requireNonNull(scanner, "Scanner must not be null.");
        this.out = Objects.requireNonNull(out, "Output stream must not be null.");
    }

    /**
     * Runs the interactive console menu loop until the user chooses Exit.
     */
    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();
            out.println();

            boolean completed = false;
            switch (choice) {
                case "1" -> completed = runWithRetry(this::handleAddTerm);
                case "2" -> completed = runWithRetry(this::submitCourseInput);
                case "3" -> completed = runWithRetry(this::handleEditCourse);
                case "4" -> completed = runWithRetry(this::handleRemoveCourse);
                case "5" -> completed = runWithRetry(this::handleAnalyzeTerm);
                case "6" -> {
                    out.println("Goodbye.");
                    running = false;
                }
                default -> displayError("Invalid option. Please choose a number from 1 to 6.");
            }

            if (running && completed) {
                pauseForMenu();
            }
        }
    }

    /**
     * Runs a menu action and loops back on validation/input errors so the user
     * can try again without returning to the main menu. Typing 'cancel' exits
     * back to the main menu immediately.
     *
     * @return true if the action succeeded, false if cancelled or input ended
     */
    private boolean runWithRetry(Runnable action) {
        while (true) {
            try {
                action.run();
                return true;
            } catch (ActionCancelledException e) {
                out.println("Cancelled. Returning to main menu.");
                return false;
            } catch (InputEndedException e) {
                return false;
            } catch (RuntimeException e) {
                displayError(e.getMessage());
                out.println("Please try again, or type 'cancel' to return to the main menu.");
                out.println();
            }
        }
    }

    private void printMenu() {
        out.println();
        out.println("========================================");
        out.println("        Academic Grade Analyzer");
        out.println("========================================");
        out.println("1. Add Term");
        out.println("2. Add Course");
        out.println("3. Edit Course");
        out.println("4. Remove Course");
        out.println("5. Analyze Term");
        out.println("6. Exit");
        out.println();
        out.print("Choose an option (1-6): ");
        out.flush();
    }

    private void handleAddTerm() {
        String termId = readLine("Term ID: ");
        String termName = readLine("Term name: ");
        controller.addTerm(termId, termName);
        out.println("Term added.");
    }

    public void submitCourseInput() {
        String termId = readLine("Term ID: ");
        String code = readLine("Course code: ");
        double mark = readDouble("Mark: ", "Mark must be a number.");
        double credits = readDouble("Credits: ", "Credits must be a number.");
        controller.addCourse(termId, code, mark, credits);
        out.println("Course added.");
    }

    private void handleEditCourse() {
        String termId = readLine("Term ID: ");
        int index = readInt("Course index (first course is 0): ", "Course index must be a whole number.");
        String newCode = readLine("New course code: ");
        double mark = readDouble("Mark: ", "Mark must be a number.");
        double credits = readDouble("Credits: ", "Credits must be a number.");
        controller.editCourse(termId, index, newCode, mark, credits);
        out.println("Course updated.");
    }

    private void handleRemoveCourse() {
        String termId = readLine("Term ID: ");
        int index = readInt("Course index (first course is 0): ", "Course index must be a whole number.");
        controller.removeCourse(termId, index);
        out.println("Course removed.");
    }

    private void handleAnalyzeTerm() {
        String termId = readLine("Term ID: ");
        requestAnalysis(termId);
    }

    public void requestAnalysis(String termId) {
        AnalysisResult result = controller.analyze(termId);
        displayResult(result);
    }

    public void displayResult(AnalysisResult result) {
        out.println("----------------------------------------");
        out.println(result.getSummary());
        out.println("----------------------------------------");
    }

    public void displayError(String message) {
        out.println("Error: " + message);
    }

    private void pauseForMenu() {
        out.println();
        out.print("Press Enter to return to the main menu...");
        out.flush();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    private String readLine(String prompt) {
        out.print(prompt);
        out.flush();
        if (!scanner.hasNextLine()) {
            throw new InputEndedException();
        }
        String line = scanner.nextLine();
        if (line.trim().equalsIgnoreCase("cancel")) {
            throw new ActionCancelledException();
        }
        return line;
    }

    private double readDouble(String prompt, String errorMessage) {
        String raw = readLine(prompt).trim();
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private int readInt(String prompt, String errorMessage) {
        String raw = readLine(prompt).trim();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static final class ActionCancelledException extends RuntimeException {
    }

    private static final class InputEndedException extends RuntimeException {
    }
}