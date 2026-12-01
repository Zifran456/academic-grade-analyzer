package com.gradeanalyzer.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StandingPolicyTest {

    @Test
    void GetMinGoodStandingGpa_DefaultRules_ReturnsTwoPointZero() {
        StandingRules rules = new StandingRules();

        assertEquals(2.00, rules.getMinGoodStandingGpa());
    }
}
