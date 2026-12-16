package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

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
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Checks whether a department name contains only letters or spaces.
     * @param departmentName the name to check
     * @return true if the name is valid, false if invalid
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char character = departmentName.charAt(i);
            boolean isUppercaseLetter = character >= 'A' && character <= 'Z';
            boolean isLowercaseLetter = character >= 'a' && character <= 'z';
            if (!(isUppercaseLetter || isLowercaseLetter) && character != ' ') {
                return false;
            }
        }
        return true;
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
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
