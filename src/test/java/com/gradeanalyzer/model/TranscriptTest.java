package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TranscriptTest {

    @Test
    void GetTerms_NewTranscript_ReturnsEmptyList() {
        Transcript transcript = new Transcript();

        assertEquals(List.of(), transcript.getTerms());
    }

    @Test
    void AddTerm_ValidTerm_StoresTerm() {
        Transcript transcript = new Transcript();

        transcript.addTerm("FALL-2026", "Fall 2026");

        assertEquals(List.of("FALL-2026"), transcript.getTerms().stream().map(Term::getId).toList());
    }

    @Test
    void GetTerms_MultipleTerms_ReturnsTermsInAddedOrder() {
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.addTerm("FALL-2026", "Fall 2026");

        assertEquals(
            List.of("WINTER-2026", "FALL-2026"),
            transcript.getTerms().stream().map(Term::getId).toList()
        );
    }

    @Test
    void AddTerm_DuplicateIdWithWhitespace_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");

        assertThrows(IllegalArgumentException.class,
            () -> transcript.addTerm("  FALL-2026  ", "Another term"));
    }

    @Test
    void AddTerm_NullId_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();

        assertThrows(IllegalArgumentException.class, () -> transcript.addTerm(null, "Fall 2026"));
    }

    @Test
    void AddTerm_BlankId_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();

        assertThrows(IllegalArgumentException.class, () -> transcript.addTerm("   ", "Fall 2026"));
    }

    @Test
    void AddTerm_NullName_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();

        assertThrows(IllegalArgumentException.class, () -> transcript.addTerm("FALL-2026", null));
    }

    @Test
    void AddTerm_BlankName_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();

        assertThrows(IllegalArgumentException.class, () -> transcript.addTerm("FALL-2026", "   "));
    }

    @Test
    void GetTerm_ExistingIdWithWhitespace_ReturnsStoredTerm() {
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");
        Term storedTerm = transcript.getTerms().get(0);

        assertSame(storedTerm, transcript.getTerm("  FALL-2026  "));
    }

    @Test
    void GetTerm_UnknownId_ThrowsIllegalArgumentException() {
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");

        assertThrows(IllegalArgumentException.class, () -> transcript.getTerm("WINTER-2027"));
    }

    @Test
    void GetTerms_ModifyReturnedList_ThrowsUnsupportedOperationException() {
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");
        List<Term> terms = transcript.getTerms();

        assertThrows(UnsupportedOperationException.class, () -> terms.remove(0));
    }

    @Test
    void GetAllCourses_NoTerms_ReturnsEmptyList() {
        Transcript transcript = new Transcript();

        assertEquals(List.of(), transcript.getAllCourses());
    }

    @Test
    void GetAllCourses_MultipleTerms_ReturnsEveryCourseInOrder() {
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.addTerm("SPRING-2026", "Spring 2026");
        transcript.addTerm("FALL-2026", "Fall 2026");
        Term winter = transcript.getTerm("WINTER-2026");
        Term fall = transcript.getTerm("FALL-2026");
        CourseRecord firstCourse = new CourseRecord("ENSE 374", 85.0, 3.0);
        CourseRecord secondCourse = new CourseRecord("ENSE 352", 80.0, 3.0);
        CourseRecord thirdCourse = new CourseRecord("ENSE 375", 90.0, 3.0);
        winter.addCourse(firstCourse);
        winter.addCourse(secondCourse);
        fall.addCourse(thirdCourse);

        assertEquals(List.of(firstCourse, secondCourse, thirdCourse), transcript.getAllCourses());
    }

    @Test
    void GetAllCourses_ModifyReturnedList_ThrowsUnsupportedOperationException() {
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");
        transcript.getTerm("FALL-2026").addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));
        List<CourseRecord> courses = transcript.getAllCourses();

        assertThrows(UnsupportedOperationException.class, () -> courses.remove(0));
    }
}
