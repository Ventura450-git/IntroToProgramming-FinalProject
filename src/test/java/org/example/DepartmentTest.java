package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DepartmentTest {
    @Test
    void testIsDepartmentNameValid_LettersAndSpaces() {
        String input = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_EmptyName() {
        String input = "";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_NameContainsDigit() {
        String input = "Computer Science 2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_NameContainsPunctuation() {
        String input = "Computer-Science";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_NullInput() {
        String input = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_ValidDepartmentName() {
        String input = "cOMPUTER science";
        String expected = "Computer Science";
        Department result = new Department(input);
        Assertions.assertEquals(expected, result.getDepartmentName());
    }

    @Test
    void testConstructor_InvalidDepartmentName() {
        String input = "Science 101";
        String expected = null;
        Department result = new Department(input);
        Assertions.assertEquals(expected, result.getDepartmentName());
    }

    @Test
    void testGetNextId_ValidDepartmentCreated() {
        Department input = new Department("Mathematics");
        int expected = Integer.parseInt(input.getDepartmentId().substring(1)) + 1;
        int result = Department.getNextId();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_ValidDepartmentName() {
        String input = "applied MATH";
        String expected = "Applied Math";
        Department result = new Department("Mathematics");
        result.setDepartmentName(input);
        Assertions.assertEquals(expected, result.getDepartmentName());
    }

    @Test
    void testSetDepartmentName_InvalidDepartmentName() {
        String input = "Math 101";
        String expected = "Mathematics";
        Department result = new Department(expected);
        result.setDepartmentName(input);
        Assertions.assertEquals(expected, result.getDepartmentName());
    }

    @Test
    void testToString_DepartmentName() {
        String input = "biology";
        String expected = "Biology";
        Department result = new Department(input);
        Assertions.assertEquals(true, result.toString().contains(expected));
    }
}
