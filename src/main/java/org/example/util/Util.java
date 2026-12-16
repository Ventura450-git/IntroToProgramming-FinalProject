package org.example.util;

/**
 * Gives title case formatting
 */
public class Util {
    /**
     * Converts each word in a string to title case
     * @param str the input string
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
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
