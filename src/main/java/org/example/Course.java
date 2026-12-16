package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages a course's assignments, students, and scores
 */
@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    /**
     * Creates a course with a generated ID and empty lists for assignments,
     * students, and final scores
     * @param courseName the course name
     * @param credits the course credits
     * @param department the department for the course
     */
    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId);
        nextId++;
        this.courseName = toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Checks whether the weights of this course's assignments total 100.
     * @return true if the total assignment weight is 100
     */
    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;

        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }

        return Math.abs(totalWeight - 100) < 0.00001;
    }

    /**
     * Adds a student and their score entries.
     * @param student the student
     * @return true if the student was added, false if not
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        finalScores.add(null);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Calculates each student's weighted average score.
     * @return the weighted averages
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int studentIndex = 0; studentIndex < registeredStudents.size(); studentIndex++) {
            double weightedScore = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(studentIndex);
                if (score != null) {
                    weightedScore += score * assignment.getWeight() / 100;
                }
            }

            averages[studentIndex] = (int) Math.round(weightedScore);
        }

        return averages;
    }

    /**
     * Adds an assignment and creates a null score entry for every registered
     * student
     * @param assignmentName the name of the assignment
     * @param weight the assignment weight
     * @return true after the assignment has been added
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (Student student : registeredStudents) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Generates assignment scores and calculates each student's final score.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * Displays assignment scores, student final scores, and assignment
     * averages
     */
    public void displayScores() {
        System.out.printf("Course: %s (%s)%n", courseName, courseId);
        System.out.printf("%-25s", "Student");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        for (int studentIndex = 0; studentIndex < registeredStudents.size(); studentIndex++) {
            System.out.printf("%-25s", registeredStudents.get(studentIndex).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(studentIndex);
                printScore(score);
            }

            Integer finalScore = studentIndex < finalScores.size()
                    ? finalScores.get(studentIndex)
                    : null;
            printScore(finalScore);
            System.out.println();
        }

        System.out.printf("%-25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }
        System.out.println();
    }

    /**
     * Returns a representation of the course.
     * @return the course ID, name, credits, and department name
     */
    public String toSimplifiedString() {
        String departmentName = department == null ? null : department.getDepartmentName();
        return courseId + ", " + courseName + ", " + credits + ", " + departmentName;
    }

    /**
     * Returns the next course ID number that will be assigned.
     * @return the next ID number
     */
    public static int getNextId() {
        return nextId;
    }

    /**
     * Returns the course, assignments, students, and weight status
     * @return this course as a string
     */
    @Override
    public String toString() {
        String assignmentDetails = "";
        for (int i = 0; i < assignments.size(); i++) {
            if (i > 0) {
                assignmentDetails += ", ";
            }
            assignmentDetails += assignments.get(i);
        }

        String studentDetails = "";
        for (int i = 0; i < registeredStudents.size(); i++) {
            if (i > 0) {
                studentDetails += "; ";
            }
            studentDetails += registeredStudents.get(i).toSimplifiedString();
        }

        String departmentName = department == null ? null : department.getDepartmentName();
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + departmentName + '\'' +
                ", assignments=[" + assignmentDetails + "]" +
                ", registeredStudents=[" + studentDetails + "]" +
                ", assignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }

    private static void printScore(Integer score) {
        if (score == null) {
            System.out.printf("%15s", "--");
        } else {
            System.out.printf("%15d", score);
        }
    }

    private static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String titleCase = "";
        boolean capitalizeNextLetter = true;

        for (int i = 0; i < str.length(); i++) {
            char character = str.charAt(i);

            if (character == ' ') {
                titleCase += character;
                capitalizeNextLetter = true;
            } else if (capitalizeNextLetter) {
                titleCase += str.substring(i, i + 1).toUpperCase();
                capitalizeNextLetter = false;
            } else {
                titleCase += str.substring(i, i + 1).toLowerCase();
            }
        }

        return titleCase;
    }
}
