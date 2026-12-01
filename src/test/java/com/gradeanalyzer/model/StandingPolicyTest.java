package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StandingPolicyTest {

    @Test
    void GetMinGoodStandingGpa_DefaultRules_ReturnsTwoPointZero() {
        StandingRules rules = new StandingRules();

        assertEquals(2.00, rules.getMinGoodStandingGpa());
    }

    @Test
    void GetMinGoodStandingGpa_CustomRules_ReturnsSuppliedThreshold() {
        StandingRules rules = new StandingRules(2.50);

        assertEquals(2.50, rules.getMinGoodStandingGpa());
    }

    @Test
    void EvaluateNextStanding_GoodStandingWithBothGpasAtThreshold_RemainsInGoodStanding() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("GOOD_STANDING", policy.evaluateNextStanding(
            "GOOD_STANDING", OptionalDouble.of(2.00), OptionalDouble.of(2.00)
        ));
    }

    @Test
    void EvaluateNextStanding_GoodStandingWithLowCumulativeGpa_MovesToProbation() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_PROBATION", policy.evaluateNextStanding(
            "GOOD_STANDING", OptionalDouble.of(2.01), OptionalDouble.of(1.99)
        ));
    }

    @Test
    void EvaluateNextStanding_GoodStandingWithLowTermGpa_MovesToProbation() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_PROBATION", policy.evaluateNextStanding(
            "GOOD_STANDING", OptionalDouble.of(1.99), OptionalDouble.of(2.01)
        ));
    }

    @Test
    void EvaluateNextStanding_GoodStandingWithBothGpasBelowThreshold_MovesToProbation() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_PROBATION", policy.evaluateNextStanding(
            "GOOD_STANDING", OptionalDouble.of(1.99), OptionalDouble.of(1.99)
        ));
    }

    @Test
    void EvaluateNextStanding_ProbationWithBothGpasMeetingThreshold_ReturnsToGoodStanding() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("GOOD_STANDING", policy.evaluateNextStanding(
            "ACADEMIC_PROBATION", OptionalDouble.of(2.00), OptionalDouble.of(2.01)
        ));
    }

    @Test
    void EvaluateNextStanding_ProbationWithLowCumulativeGpa_RemainsOnProbation() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_PROBATION", policy.evaluateNextStanding(
            "ACADEMIC_PROBATION", OptionalDouble.of(2.01), OptionalDouble.of(1.99)
        ));
    }

    @Test
    void EvaluateNextStanding_ProbationWithLowTermGpa_MovesToSuspension() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_SUSPENSION", policy.evaluateNextStanding(
            "ACADEMIC_PROBATION", OptionalDouble.of(1.99), OptionalDouble.of(2.01)
        ));
    }

    @Test
    void EvaluateNextStanding_SuspensionWithBothGpasAboveThreshold_RemainsSuspended() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("ACADEMIC_SUSPENSION", policy.evaluateNextStanding(
            "ACADEMIC_SUSPENSION", OptionalDouble.of(2.01), OptionalDouble.of(2.01)
        ));
    }

    @Test
    void EvaluateNextStanding_MissingTermGpa_ReturnsStandingUnavailable() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("STANDING_UNAVAILABLE", policy.evaluateNextStanding(
            "GOOD_STANDING", OptionalDouble.empty(), OptionalDouble.of(2.00)
        ));
    }

    @Test
    void EvaluateNextStanding_MissingCumulativeGpa_ReturnsStandingUnavailable() {
        StandingPolicy policy = new StandingPolicy();

        assertEquals("STANDING_UNAVAILABLE", policy.evaluateNextStanding(
            "ACADEMIC_SUSPENSION", OptionalDouble.of(2.00), OptionalDouble.empty()
        ));
    }

    @Test
    void Evaluate_SuspensionFollowedByImprovedGpas_RemainsSuspended() {
        StandingPolicy policy = new StandingPolicy();
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.getTerm("WINTER-2026").addCourse(new CourseRecord("ENSE 271", 55.0, 3.0));
        transcript.addTerm("SPRING-2026", "Spring 2026");
        transcript.getTerm("SPRING-2026").addCourse(new CourseRecord("ENSE 374", 55.0, 3.0));
        transcript.addTerm("FALL-2026", "Fall 2026");
        transcript.getTerm("FALL-2026").addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));

        assertEquals("ACADEMIC_SUSPENSION", policy.evaluate(
            OptionalDouble.of(4.00), OptionalDouble.of(2.00), transcript
        ));
    }

    @Test
    void Evaluate_ProbationFollowedByImprovedGpas_ReturnsToGoodStanding() {
        StandingPolicy policy = new StandingPolicy();
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.getTerm("WINTER-2026").addCourse(new CourseRecord("ENSE 271", 55.0, 3.0));
        String firstStanding = policy.evaluate(OptionalDouble.of(1.00), OptionalDouble.of(1.00), transcript);

        transcript.addTerm("FALL-2026", "Fall 2026");
        transcript.getTerm("FALL-2026").addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));
        String secondStanding = policy.evaluate(OptionalDouble.of(4.00), OptionalDouble.of(2.50), transcript);

        assertEquals(List.of("ACADEMIC_PROBATION", "GOOD_STANDING"), List.of(firstStanding, secondStanding));
    }

    @Test
    void Evaluate_EmptyTermBetweenLowGpas_PreservesProbationForNextTerm() {
        StandingPolicy policy = new StandingPolicy();
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.getTerm("WINTER-2026").addCourse(new CourseRecord("ENSE 271", 55.0, 3.0));
        transcript.addTerm("SPRING-2026", "Spring 2026");
        transcript.addTerm("FALL-2026", "Fall 2026");
        transcript.getTerm("FALL-2026").addCourse(new CourseRecord("ENSE 375", 55.0, 3.0));

        assertEquals("ACADEMIC_SUSPENSION", policy.evaluate(
            OptionalDouble.of(1.00), OptionalDouble.of(1.00), transcript
        ));
    }

    @Test
    void Evaluate_MissingRequestedTermGpa_ReturnsStandingUnavailable() {
        StandingPolicy policy = new StandingPolicy();
        Transcript transcript = new Transcript();
        transcript.addTerm("WINTER-2026", "Winter 2026");
        transcript.getTerm("WINTER-2026").addCourse(new CourseRecord("ENSE 271", 85.0, 3.0));
        transcript.addTerm("FALL-2026", "Fall 2026");

        assertEquals("STANDING_UNAVAILABLE", policy.evaluate(
            OptionalDouble.empty(), OptionalDouble.of(4.00), transcript
        ));
    }

    @Test
    void Evaluate_MissingRequestedCumulativeGpa_ReturnsStandingUnavailable() {
        StandingPolicy policy = new StandingPolicy();
        Transcript transcript = new Transcript();
        transcript.addTerm("FALL-2026", "Fall 2026");
        transcript.getTerm("FALL-2026").addCourse(new CourseRecord("ENSE 375", 85.0, 3.0));

        assertEquals("STANDING_UNAVAILABLE", policy.evaluate(
            OptionalDouble.of(4.00), OptionalDouble.empty(), transcript
        ));
    }
}
