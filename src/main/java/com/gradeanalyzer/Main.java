package com.gradeanalyzer;

import com.gradeanalyzer.controller.AnalyzerController;
import com.gradeanalyzer.view.AnalyzerView;

import java.util.Scanner;

/** Launches the Academic Grade Analyzer. */
public final class Main {

    private Main() {
    }

    /** Connects the application components and starts the console menu. */
    public static void main(String[] args) {
        AnalyzerController controller = new AnalyzerController();

        try (Scanner input = new Scanner(System.in)) {
            AnalyzerView view = new AnalyzerView(controller, input, System.out);
            view.start();
        }
    }
}