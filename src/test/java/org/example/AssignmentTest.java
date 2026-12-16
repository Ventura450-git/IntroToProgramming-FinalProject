package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class AssignmentTest {
    @Test
    void testConstructor_AssignmentDetails() {
        String input = "Midterm";
        Assignment result = new Assignment(input, 40);
        Assertions.assertEquals(input, result.getAssignmentName());
        Assertions.assertEquals(40, result.getWeight());
        Assertions.assertEquals(0, result.getScores().size());
    }

    @Test
    void testCalcAssignmentAvg_ScoresWithNullEntry() {
        Assignment input = new Assignment("Quiz", 20);
        input.setScores(new ArrayList<>());
        input.getScores().add(80);
        input.getScores().add(null);
        input.getScores().add(90);
        double expected = 85;
        double result = input.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_NoScores() {
        Assignment input = new Assignment("Quiz", 20);
        double expected = 0;
        double result = input.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_ScoresWithinRange() {
        Assignment input = new Assignment("Exam", 60);
        input.setScores(new ArrayList<>());
        for (int i = 0; i < 100; i++) {
            input.getScores().add(null);
        }
        input.generateRandomScore();
        Assertions.assertEquals(100, input.getScores().size());
        for (Integer score : input.getScores()) {
            boolean expected = true;
            boolean result = score >= 0 && score <= 100;
            Assertions.assertEquals(expected, result);
        }
    }

    @Test
    void testToString_AssignmentDetails() {
        String expectedName = "Final Exam";
        Assignment input = new Assignment(expectedName, 40);
        String result = input.toString();
        Assertions.assertEquals(true, result.contains(input.getAssignmentId()));
        Assertions.assertEquals(true, result.contains(expectedName));
        Assertions.assertEquals(true, result.contains("40.0"));
    }
}
