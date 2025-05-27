package de.tum.ise;


import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testGetCourseTitle() {
        String expectedTitle = "Software Engineering";
        Course course = new Course(expectedTitle);
        assertEquals(expectedTitle, course.getTitle());
    }

    @Test
    void testNoAttendees() {
        Course course = new Course("Test Course");
        assertEquals(0, course.getNumberOfAttendees());
    }

    @Test
    void testThreeAttendees() {
        Course course = new Course("Test Course");
        Student student1 = new Student("John", "Doe", "01.01.2000", "CS", "Math");
        Student student2 = new Student("Jane", "Smith", "02.02.2000", "EE", "Physics");
        Student student3 = new Student("Bob", "Johnson", "03.03.2000", "ME", "Chemistry");

        course.addAttendee(student1);
        course.addAttendee(student2);
        course.addAttendee(student3);

        assertEquals(3, course.getNumberOfAttendees());
    }
}