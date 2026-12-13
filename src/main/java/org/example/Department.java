package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Stores a department and assigns it a department ID.
 */
@Getter
@ToString
@EqualsAndHashCode
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /**
     * Creates a department if its name contains only letters and spaces.
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Checks whether a department name contains at least one letter and only
     * letters or spaces.
     * @param departmentName the name to check
     * @return true if the name is valid, false if invalid
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        boolean containsLetter = false;
        for (int i = 0; i < departmentName.length(); i++) {
            char character = departmentName.charAt(i);
            boolean isUppercaseLetter = character >= 'A' && character <= 'Z';
            boolean isLowercaseLetter = character >= 'a' && character <= 'z';
            if (isUppercaseLetter || isLowercaseLetter) {
                containsLetter = true;
            } else if (character != ' ') {
                return false;
            }
        }
        return containsLetter;
    }

    /**
     * Returns the next department ID value that will be assigned.
     * @return the next ID number
     */
    public static int getNextId() {
        return nextId;
    }

    /**
     * Sets the department name when it is valid.
     * Invalid values leave the current name unchanged.
     * @param departmentName the name to set
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = toTitleCase(departmentName);
        }
    }

    private static String toTitleCase(String str) {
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
