package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AddressTest {
    @Test
    void testIsPostalCodeValid_ValidPostalCode() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_LowercasePostalCode() {
        String input = "a1b2c3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_PostalCodeTooShort() {
        String input = "A1B2C";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_PostalCodeTooLong() {
        String input = "A1B2C34";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_InvalidCharacter() {
        String input = "A1B-C3";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_NullInput() {
        String input = null;
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_ValidPostalCode() {
        String input = "a1b2c3";
        String expected = "A1B2C3";
        Address result = new Address(123, "Main Street", "Montreal", Address.Province.QC, input);
        Assertions.assertEquals(expected, result.getPostalCode());
    }

    @Test
    void testConstructor_InvalidPostalCode() {
        String input = "invalid";
        String expected = null;
        Address result = new Address(123, "Main Street", "Montreal", Address.Province.QC, input);
        Assertions.assertEquals(expected, result.getPostalCode());
    }

    @Test
    void testSetPostalCode_ValidPostalCode() {
        String input = "d4e5f6";
        String expected = "D4E5F6";
        Address result = new Address(123, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        result.setPostalCode(input);
        Assertions.assertEquals(expected, result.getPostalCode());
    }

    @Test
    void testSetPostalCode_InvalidPostalCode() {
        String input = "invalid";
        String expected = "A1B2C3";
        Address result = new Address(123, "Main Street", "Montreal", Address.Province.QC, expected);
        result.setPostalCode(input);
        Assertions.assertEquals(expected, result.getPostalCode());
    }
}
