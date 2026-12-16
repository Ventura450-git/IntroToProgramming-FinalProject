package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StudentTest {
    private Address createAddress() {
        return new Address(10, "Oak Street", "Montreal", Address.Province.QC, "A1B2C3");
    }

    @Test
    void testConstructor_StudentNameAndEmptyCourses() {
        String input = "aLEX smith";
        String expected = "Alex Smith";
        Student result = new Student(input, Student.Gender.MALE, createAddress(), new Department("Science"));
        Assertions.assertEquals(expected, result.getStudentName());
        Assertions.assertEquals(0, result.getRegisteredCourses().size());
    }

    @Test
    void testRegisterCourse_NewCourse() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment 1", 100);
        Student input = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), department);
        boolean expected = true;
        boolean result = input.registerCourse(course);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, input.getRegisteredCourses().size());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(null, course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void testRegisterCourse_CourseAlreadyRegistered() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 3, department);
        Student input = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), department);
        input.registerCourse(course);
        boolean expected = false;
        boolean result = input.registerCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_RegisteredCourse() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 3, department);
        Student input = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), department);
        input.registerCourse(course);
        boolean expected = true;
        boolean result = input.dropCourse(course);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(0, input.getRegisteredCourses().size());
        Assertions.assertEquals(0, course.getRegisteredStudents().size());
    }

    @Test
    void testDropCourse_CourseNotRegistered() {
        Department department = new Department("Science");
        Course input = new Course("Programming 1", 3, department);
        Student student = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), department);
        boolean expected = false;
        boolean result = student.dropCourse(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetStudentName_NameInTitleCase() {
        String input = "jORDAN lee";
        String expected = "Jordan Lee";
        Student result = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), new Department("Science"));
        result.setStudentName(input);
        Assertions.assertEquals(expected, result.getStudentName());
    }

    @Test
    void testToSimplifiedString_StudentDetails() {
        String expectedName = "Taylor Reed";
        Student input = new Student(expectedName, Student.Gender.FEMALE, createAddress(), new Department("Science"));
        String result = input.toSimplifiedString();
        Assertions.assertEquals(true, result.contains(input.getStudentId()));
        Assertions.assertEquals(true, result.contains(expectedName));
        Assertions.assertEquals(true, result.contains("Science"));
    }

    @Test
    void testToString_StudentAndRegisteredCourseDetails() {
        Department department = new Department("Science");
        Student input = new Student("Taylor Reed", Student.Gender.FEMALE, createAddress(), department);
        Course course = new Course("Programming 1", 3, department);
        input.registerCourse(course);
        String result = input.toString();
        Assertions.assertEquals(true, result.contains(input.getStudentId()));
        Assertions.assertEquals(true, result.contains("Taylor Reed"));
        Assertions.assertEquals(true, result.contains("FEMALE"));
        Assertions.assertEquals(true, result.contains(course.getCourseId()));
        Assertions.assertEquals(true, result.contains("Programming 1"));
        Assertions.assertEquals(true, result.contains("Science"));
    }
}
