package com.gradeanalyzer.view;

import com.gradeanalyzer.controller.AnalyzerController;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.OptionalDouble;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnalyzerUseCaseTest {

    @Test
    void start_addTermAddCourseAndAnalyze_displaysGpa() {
        AnalyzerController controller = new AnalyzerController();

        String output = runMenu(controller, """
            1
            FALL
            Fall

            2
            FALL
            ENSE375
            85
            3

            5
            FALL

            6
            """);

        assertTrue(output.contains("4.00"), output);
    }

    @Test
    void start_editCourse_updatesTermGpa() {
        AnalyzerController controller = controllerWithCourse();

        runMenu(controller, """
            3
            FALL
            0
            ENSE375
            65
            3

            6
            """);

        assertEquals(OptionalDouble.of(2.0), controller.analyze("FALL").getTermGPA());
    }

    @Test
    void start_removeLastCourse_displaysUnavailableGpa() {
        AnalyzerController controller = controllerWithCourse();

        String output = runMenu(controller, """
            4
            FALL
            0

            5
            FALL

            6
            """);

        assertTrue(output.contains("GPA unavailable"), output);
    }

    @Test
    void start_nonNumericMark_displaysError() {
        AnalyzerController controller = controllerWithCourse();

        String output = runMenu(controller, """
            2
            FALL
            STAT251
            abc
            cancel
            6
            """);

        assertTrue(output.contains("Error: Mark must be a number."), output);
    }

    @Test
    void start_invalidMarkThenAnalyze_returnsToMenuForNextRequest() {
        AnalyzerController controller = controllerWithCourse();

        String output = runMenu(controller, """
            2
            FALL
            STAT251
            101
            3
            cancel
            5
            FALL

            6
            """);

        assertTrue(output.contains("4.00"), output);
    }

    @Test
    void start_analyzeMissingTerm_displaysError() {
        String output = runMenu(new AnalyzerController(), """
            5
            MISSING
            cancel
            6
            """);

        assertTrue(output.contains("Error:"), output);
    }

    private AnalyzerController controllerWithCourse() {
        AnalyzerController controller = new AnalyzerController();
        controller.addTerm("FALL", "Fall");
        controller.addCourse("FALL", "ENSE375", 85, 3);
        return controller;
    }

    private String runMenu(AnalyzerController controller, String commands) {
        ByteArrayInputStream input = new ByteArrayInputStream(
            commands.getBytes(StandardCharsets.UTF_8)
        );
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (Scanner scanner = new Scanner(input, StandardCharsets.UTF_8);
             PrintStream printer = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            new AnalyzerView(controller, scanner, printer).start();
        }

        return output.toString(StandardCharsets.UTF_8);
    }
}