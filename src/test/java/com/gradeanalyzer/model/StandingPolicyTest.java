package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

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
}
