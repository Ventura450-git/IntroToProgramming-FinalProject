package org.example;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores a student's information and manages course registration.
 */
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Student {
    @EqualsAndHashCode.Include
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    /** Available student genders. */
    public enum Gender {
        MALE,
        FEMALE
    }

    /**
     * Creates a student with a generated ID and a course list.
     * @param studentName the student's name
     * @param gender the student's gender
     * @param address the student's address
     * @param department the student's department
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Registers the student in a course and adds a score for each
     * assignment in the course.
     * @param course the course to register in
     * @return true if registration succeeded, false if failed
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Drops student's registration from a course.
     * @param course the course to drop
     * @return true if the student was registered and was removed, false if not
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        return true;
    }

    /**
     * Returns a concise representation for use in a course description.
     * @return the student ID, name, and department name
     */
    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", " + department.getDepartmentName();
    }

    /**
     * Sets the student's name in title case.
     * @param studentName the student's name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Returns the student's details and concise descriptions of registered
     * courses.
     * @return the student's details as a string
     */
    @Override
    public String toString() {
        String courses = "";

        for (int i = 0; i < registeredCourses.size(); i++) {
            if (i > 0) {
                courses += "; ";
            }
            Course course = registeredCourses.get(i);
            courses += course.getCourseId() + ", " + course.getCourseName() + ", "
                    + course.getDepartment().getDepartmentName();
        }

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[" + courses + "]" +
                '}';
    }
}
