package org.example.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UtilTest {
    @Test
    void testToTitleCase_LowercaseWords() {
        String input = "computer science and math";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_MixedCapitalizationAndSpaces() {
        String input = "yI  wANG";
        String expected = "Yi  Wang";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }
}
