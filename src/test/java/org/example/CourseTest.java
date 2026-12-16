package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class CourseTest {
    private Department createDepartment() {
        return new Department("Computer Science");
    }

    @Test
    void testConstructor_CourseNameAndLists() {
        String input = "pROGRAMMING 1";
        Course result = new Course(input, 3, createDepartment());
        Assertions.assertEquals("Programming 1", result.getCourseName());
        Assertions.assertEquals(0, result.getAssignments().size());
        Assertions.assertEquals(0, result.getRegisteredStudents().size());
    }

    @Test
    void testSetCourseName_NameInTitleCase() {
        String input = "aDVANCED programming";
        String expected = "Advanced Programming";
        Course result = new Course("Programming 1", 3, createDepartment());
        result.setCourseName(input);
        Assertions.assertEquals(expected, result.getCourseName());
    }

    @Test
    void testIsAssignmentWeightValid_WeightsDoNotTotalOneHundred() {
        Course input = new Course("Programming 1", 3, createDepartment());
        boolean expected = false;
        boolean result = input.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_WeightsTotalOneHundred() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 40);
        input.addAssignment("Assignment 2", 60);
        boolean expected = true;
        boolean result = input.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_NewStudent() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 100);
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        boolean expected = true;
        boolean result = input.registerStudent(student);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, input.getRegisteredStudents().size());
        Assertions.assertEquals(null, input.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(null, input.getFinalScores().get(0));
    }

    @Test
    void testRegisterStudent_StudentAlreadyRegistered() {
        Course input = new Course("Programming 1", 3, createDepartment());
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        input.registerStudent(student);
        boolean expected = false;
        boolean result = input.registerStudent(student);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_WeightedScores() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 40);
        input.addAssignment("Assignment 2", 60);
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        input.registerStudent(student);
        input.getAssignments().get(0).getScores().set(0, 80);
        input.getAssignments().get(1).getScores().set(0, 90);
        int expected = 86;
        int result = input.calcStudentsAverage()[0];
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testAddAssignment_InitializesStudentScores() {
        Course input = new Course("Programming 1", 3, createDepartment());
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        input.registerStudent(student);
        boolean expected = true;
        boolean result = input.addAssignment("Assignment 1", 100);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, input.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(null, input.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void testGenerateScores_AssignmentAndFinalScores() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 100);
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        input.registerStudent(student);
        input.generateScores();
        Integer expected = input.getAssignments().get(0).getScores().get(0);
        Integer result = input.getFinalScores().get(0);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDisplayScores_CourseStudentAndAverageRows() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 100);
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE,
                new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3"), createDepartment());
        input.registerStudent(student);
        input.generateScores();
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        try {
            input.displayScores();
        } finally {
            System.setOut(originalOutput);
        }
        String result = output.toString();
        Assertions.assertEquals(true, result.contains("Course: Programming 1"));
        Assertions.assertEquals(true, result.contains("Taylor Reed"));
        Assertions.assertEquals(true, result.contains("Average"));
    }

    @Test
    void testToSimplifiedString_CourseDetails() {
        Course input = new Course("Programming 1", 3, createDepartment());
        String result = input.toSimplifiedString();
        Assertions.assertEquals(true, result.contains(input.getCourseId()));
        Assertions.assertEquals(true, result.contains("Programming 1"));
        Assertions.assertEquals(true, result.contains("3.0"));
        Assertions.assertEquals(true, result.contains("Computer Science"));
    }

    @Test
    void testToString_CourseDetailsAndWeightStatus() {
        Course input = new Course("Programming 1", 3, createDepartment());
        input.addAssignment("Assignment 1", 100);
        String result = input.toString();
        Assertions.assertEquals(true, result.contains("Programming 1"));
        Assertions.assertEquals(true, result.contains("assignmentWeightValid=true"));
    }
}
