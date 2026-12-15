package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Stores an assignment's details and the scores recorded for its students
 */
@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    /**
     * Creates an assignment with an automatically generated ID and an empty
     * score list.
     * @param assignmentName the name of the assignment
     * @param weight the assignment's weight in the course
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average of the scores.
     * @return the average score, or 0 if there are no scores yet
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    /**
     * Generates a score for every entry in the score list using the specified
     * score distribution.
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int category = random.nextInt(0, 11);
            int score;

            if (category == 0) {
                score = random.nextInt(0, 60);
            } else if (category == 1 || category == 2) {
                score = random.nextInt(60, 70);
            } else if (category == 3 || category == 4) {
                score = random.nextInt(70, 80);
            } else if (category >= 5 && category <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }

    /**
     * Returns the next assignment ID number that will be assigned.
     * @return the next ID number
     */
    public static int getNextId() {
        return nextId;
    }

    /**
     * Returns the assignment ID, name, and weight.
     * @return a string describing the assignment
     */
    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
