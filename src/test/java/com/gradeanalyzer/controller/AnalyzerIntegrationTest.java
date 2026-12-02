package com.gradeanalyzer.controller;

import com.gradeanalyzer.model.AnalysisResult;
import java.util.OptionalDouble;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class AnalyzerIntegrationTest {

    private AnalyzerController controller;

    @BeforeEach
    void setUp() {
        controller = new AnalyzerController();
        controller.addTerm("FALL", "Fall");
    }

    @Test
    void analyze_afterAddingCourse_returnsTermGpa() {
        controller.addCourse("FALL", "ENSE375", 85, 3);

        assertEquals(OptionalDouble.of(4.0), controller.analyze("FALL").getTermGPA());
    }

    @Test
    void analyze_afterEditingCourse_returnsUpdatedGpa() {
        controller.addCourse("FALL", "ENSE375", 85, 3);
        controller.editCourse("FALL", 0, "ENSE375", 65, 3);

        assertEquals(OptionalDouble.of(2.0), controller.analyze("FALL").getTermGPA());
    }

    @Test
    void analyze_afterRemovingLastCourse_returnsUnavailableGpa() {
        controller.addCourse("FALL", "ENSE375", 85, 3);
        controller.removeCourse("FALL", 0);

        assertEquals(OptionalDouble.empty(), controller.analyze("FALL").getTermGPA());
    }

    @Test
    void editCourse_markOutOfRange_preservesOriginalCourse() {
        controller.addCourse("FALL", "ENSE375", 85, 3);

        try {
            controller.editCourse("FALL", 0, "ENSE375", 101, 3);
        } catch (IllegalArgumentException expected) {
            // Inspect the stored course after the rejected edit.
        }

        assertEquals(OptionalDouble.of(4.0), controller.analyze("FALL").getTermGPA());
    }

    @Test
    void editCourse_markOutOfRange_throwsIllegalArgumentException() {
        controller.addCourse("FALL", "ENSE375", 85, 3);

        org.junit.jupiter.api.Assertions.assertThrows(
            IllegalArgumentException.class,
            () -> controller.editCourse("FALL", 0, "ENSE375", 101, 3)
        );
    }

    @Test
    void analyze_emptyTerm_returnsUnavailableStanding() {
        assertEquals("STANDING_UNAVAILABLE", controller.analyze("FALL").getStanding());
    }

    @Test
    void analyze_coursesAcrossTwoTerms_returnsCreditWeightedCumulativeGpa() {
        controller.addCourse("FALL", "ENSE375", 85, 3);
        controller.addTerm("WINTER", "Winter");
        controller.addCourse("WINTER", "STAT251", 65, 1);

        // (4.0 × 3 + 2.0 × 1) / 4 = 3.50
        assertEquals(
            OptionalDouble.of(3.5),
            controller.analyze("WINTER").getCumulativeGPA()
        );
    }

    @Test
    void analyze_coursesAcrossTwoTerms_returnsCombinedCredits() {
        controller.addCourse("FALL", "ENSE375", 85, 3);
        controller.addTerm("WINTER", "Winter");
        controller.addCourse("WINTER", "STAT251", 65, 1);

        assertEquals(4.0, controller.analyze("WINTER").getCumulativeCredits());
    }

    @Test
    void analyze_calledTwice_returnsNewResultEachTime() {
        AnalysisResult first = controller.analyze("FALL");

        assertNotSame(first, controller.analyze("FALL"));
    }
}
