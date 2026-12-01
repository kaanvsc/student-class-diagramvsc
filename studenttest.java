import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student s;
    private Course c1; // 4 credits
    private Course c2; // 3 credits

    @BeforeEach
    void setUp() {
        s  = new Student("Haydar", 1, "20260001");
        c1 = new Course("CSE101", "Introduction to Programming", 4);
        c2 = new Course("MAT101", "Calculus I", 3);
    }

    // TC-01
    @Test
    void constructor_setsFieldsAndInheritsFromPerson() {
        Student other = new Student("Selçuk", 2, "20260002");
        assertEquals("Selçuk", other.getName());
        assertEquals(2, other.getId());
        assertEquals("20260002", other.getStudentNo());
        assertTrue(other.getEnrolledCourses().isEmpty());
    }

    // TC-02
    @Test
    void enroll_addsCourse() {
        s.enroll(c1);
        assertEquals(1, s.getEnrolledCourses().size());
        assertTrue(s.getEnrolledCourses().contains(c1));
    }

    // TC-03
    @Test
    void enroll_sameCourseTwice_isIgnored() {
        s.enroll(c1);
        s.enroll(c1);
        assertEquals(1, s.getEnrolledCourses().size());
    }

    // TC-04
    @Test
    void enroll_multipleCourses() {
        s.enroll(c1);
        s.enroll(c2);
        assertEquals(2, s.getEnrolledCourses().size());
    }

    // TC-05
    @Test
    void drop_enrolledCourse_removesIt() {
        s.enroll(c1);
        s.enroll(c2);
        s.drop(c1);
        assertEquals(1, s.getEnrolledCourses().size());
        assertFalse(s.getEnrolledCourses().contains(c1));
    }

    // TC-06
    @Test
    void drop_notEnrolledCourse_noChange() {
        s.enroll(c1);
        s.drop(c2);
        assertEquals(1, s.getEnrolledCourses().size());
    }

    // TC-07
    @Test
    void setGrade_enrolledCourse_updatesGpa() {
        s.enroll(c1);
        s.setGrade(c1, 3.5);
        assertEquals(3.5, s.calculateGPA(), 0.0001);
    }

    // TC-08
    @Test
    void setGrade_notEnrolledCourse_isIgnored() {
        s.enroll(c1);
        s.setGrade(c2, 4.0);
        assertEquals(0.0, s.calculateGPA(), 0.0001);
    }

    // TC-09
    @Test
    void calculateGPA_noCourses_returnsZero() {
        assertEquals(0.0, s.calculateGPA(), 0.0001);
    }

    // TC-10
    @Test
    void calculateGPA_singleCourse() {
        s.enroll(c2);
        s.setGrade(c2, 3.0);
        assertEquals(3.0, s.calculateGPA(), 0.0001);
    }

    // TC-11
    @Test
    void calculateGPA_isWeightedByCredits() {
        s.enroll(c1);
        s.enroll(c2);
        s.setGrade(c1, 3.5);
        s.setGrade(c2, 3.0);
        // (3.5*4 + 3.0*3) / 7 = 23 / 7
        assertEquals(23.0 / 7.0, s.calculateGPA(), 0.0001);
    }

    // TC-12
    @Test
    void calculateGPA_enrolledButNoGradeSet_returnsZero() {
        s.enroll(c1);
        assertEquals(0.0, s.calculateGPA(), 0.0001);
    }

    // TC-13
    @Test
    void calculateGPA_afterDrop_usesRemainingCoursesOnly() {
        s.enroll(c1);
        s.enroll(c2);
        s.setGrade(c1, 4.0);
        s.setGrade(c2, 2.0);
        s.drop(c2);
        assertEquals(4.0, s.calculateGPA(), 0.0001);
    }

    // TC-14
    @Test
    void setGrade_boundaryValues_areAccepted() {
        s.enroll(c1);
        s.setGrade(c1, 0.0);
        assertEquals(0.0, s.calculateGPA(), 0.0001);
        s.setGrade(c1, 4.0);
        assertEquals(4.0, s.calculateGPA(), 0.0001);
    }

    // ---- Known defects: expected (correct) behaviour, currently FAILS ----

    // TC-15
    @Disabled("Known defect: setGrade does not validate the 0.0-4.0 range")
    @Test
    void setGrade_invalidValue_shouldBeRejected() {
        s.enroll(c1);
        assertThrows(IllegalArgumentException.class, () -> s.setGrade(c1, -1.0));
        assertThrows(IllegalArgumentException.class, () -> s.setGrade(c1, 4.5));
    }

    // TC-16
    @Disabled("Known defect: enroll(null) adds null; calculateGPA then throws NullPointerException")
    @Test
    void enroll_null_shouldBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> s.enroll(null));
    }

    // TC-17
    @Disabled("Known defect: Course has no equals(); same code but different object is enrolled twice")
    @Test
    void enroll_sameCodeDifferentObject_shouldBeIgnored() {
        s.enroll(c1);
        s.enroll(new Course("CSE101", "Introduction to Programming", 4));
        assertEquals(1, s.getEnrolledCourses().size());
    }
}
