package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TermTest {

    @Test
    void GetId_PaddedId_ReturnsTrimmedId() {
        Term term = new Term("  FALL-2026  ", "Fall 2026");

        assertEquals("FALL-2026", term.getId());
    }

    @Test
    void GetName_PaddedName_ReturnsTrimmedName() {
        Term term = new Term("FALL-2026", "  Fall 2026  ");

        assertEquals("Fall 2026", term.getName());
    }

    @Test
    void Constructor_NullId_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term(null, "Fall 2026"));
    }

    @Test
    void Constructor_BlankId_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("   ", "Fall 2026"));
    }

    @Test
    void Constructor_NullName_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("FALL-2026", null));
    }

    @Test
    void Constructor_BlankName_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Term("FALL-2026", "   "));
    }

    @Test
    void GetCourses_NewTerm_ReturnsEmptyList() {
        Term term = new Term("FALL-2026", "Fall 2026");

        assertEquals(List.of(), term.getCourses());
    }

    @Test
    void AddCourse_ValidCourse_AppendsToList() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord second = new CourseRecord("ENSE 374", 80.0, 3.0);
        term.addCourse(first);

        term.addCourse(second);

        assertEquals(List.of(first, second), term.getCourses());
    }

    @Test
    void AddCourse_NullCourse_ThrowsIllegalArgumentException() {
        Term term = new Term("FALL-2026", "Fall 2026");

        assertThrows(IllegalArgumentException.class, () -> term.addCourse(null));
    }

    @Test
    void ReplaceCourse_IndexZero_ReplacesFirstCourse() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord second = new CourseRecord("ENSE 374", 80.0, 3.0);
        CourseRecord replacement = new CourseRecord("ENSE 375", 90.0, 3.0);
        term.addCourse(first);
        term.addCourse(second);

        term.replaceCourse(0, replacement);

        assertEquals(List.of(replacement, second), term.getCourses());
    }

    @Test
    void ReplaceCourse_LastIndex_ReplacesLastCourse() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord last = new CourseRecord("ENSE 374", 80.0, 3.0);
        CourseRecord replacement = new CourseRecord("ENSE 374", 90.0, 3.0);
        term.addCourse(first);
        term.addCourse(last);
        int lastIndex = term.getCourses().size() - 1;

        term.replaceCourse(lastIndex, replacement);

        assertEquals(List.of(first, replacement), term.getCourses());
    }

    @Test
    void ReplaceCourse_NegativeIndex_ThrowsIndexOutOfBoundsException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord replacement = new CourseRecord("ENSE 375", 90.0, 3.0);
        term.addCourse(first);

        assertThrows(IndexOutOfBoundsException.class, () -> term.replaceCourse(-1, replacement));
    }

    @Test
    void ReplaceCourse_IndexAtSize_ThrowsIndexOutOfBoundsException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord replacement = new CourseRecord("ENSE 375", 90.0, 3.0);
        term.addCourse(first);
        int index = term.getCourses().size();

        assertThrows(IndexOutOfBoundsException.class, () -> term.replaceCourse(index, replacement));
    }

    @Test
    void ReplaceCourse_NullCourse_ThrowsIllegalArgumentException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        term.addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));

        assertThrows(IllegalArgumentException.class, () -> term.replaceCourse(0, null));
    }

    @Test
    void RemoveCourse_IndexZero_RemovesFirstCourse() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord second = new CourseRecord("ENSE 374", 80.0, 3.0);
        term.addCourse(first);
        term.addCourse(second);

        term.removeCourse(0);

        assertEquals(List.of(second), term.getCourses());
    }

    @Test
    void RemoveCourse_LastIndex_RemovesLastCourse() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord last = new CourseRecord("ENSE 374", 80.0, 3.0);
        term.addCourse(first);
        term.addCourse(last);
        int lastIndex = term.getCourses().size() - 1;

        term.removeCourse(lastIndex);

        assertEquals(List.of(first), term.getCourses());
    }

    @Test
    void RemoveCourse_NegativeIndex_ThrowsIndexOutOfBoundsException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        term.addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));

        assertThrows(IndexOutOfBoundsException.class, () -> term.removeCourse(-1));
    }

    @Test
    void RemoveCourse_IndexAtSize_ThrowsIndexOutOfBoundsException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        term.addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));
        int index = term.getCourses().size();

        assertThrows(IndexOutOfBoundsException.class, () -> term.removeCourse(index));
    }

    @Test
    void ReplaceCourse_RejectedNullCourse_PreservesOriginalCourse() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord original = new CourseRecord("ENSE 375", 85.0, 3.0);
        term.addCourse(original);

        try {
            term.replaceCourse(0, null);
        } catch (IllegalArgumentException expected) {
            // The null-course test covers the exception. This test checks the stored record.
        }

        assertEquals(List.of(original), term.getCourses());
    }

    @Test
    void GetCourses_ModifyReturnedList_ThrowsUnsupportedOperationException() {
        Term term = new Term("FALL-2026", "Fall 2026");
        term.addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));
        List<CourseRecord> courses = term.getCourses();

        assertThrows(UnsupportedOperationException.class, () -> courses.remove(0));
    }

    @Test
    void GetCourses_TermChanges_PreservesEarlierSnapshot() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord first = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord second = new CourseRecord("ENSE 374", 80.0, 3.0);
        term.addCourse(first);
        List<CourseRecord> snapshot = term.getCourses();

        term.addCourse(second);

        assertEquals(List.of(first), snapshot);
    }

    @Test
    void GetCourses_CourseListLifecycle_ReturnsEachState() {
        Term term = new Term("FALL-2026", "Fall 2026");
        CourseRecord original = new CourseRecord("ENSE 375", 85.0, 3.0);
        CourseRecord replacement = new CourseRecord("ENSE 375", 90.0, 3.0);
        List<CourseRecord> empty = term.getCourses();

        term.addCourse(original);
        List<CourseRecord> populated = term.getCourses();
        term.replaceCourse(0, replacement);
        List<CourseRecord> edited = term.getCourses();
        term.removeCourse(0);
        List<CourseRecord> emptied = term.getCourses();

        assertEquals(
            List.of(List.of(), List.of(original), List.of(replacement), List.of()),
            List.of(empty, populated, edited, emptied)
        );
    }
}
