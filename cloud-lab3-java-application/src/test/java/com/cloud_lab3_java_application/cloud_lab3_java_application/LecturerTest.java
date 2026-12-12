
package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LecturerTest {

    @Test
    void testDefaultConstructor() {
        Lecturer lecturer = new Lecturer();

        assertEquals(0, lecturer.getLecturerId());
        assertNull(lecturer.getLecturerName());
        assertNull(lecturer.getDepartment());
    }

    @Test
    void testParameterizedConstructor() {
        Lecturer lecturer = new Lecturer(
                1, "Mr. Silva", "Software Engineering"
        );

        assertEquals(1, lecturer.getLecturerId());
        assertEquals("Mr. Silva", lecturer.getLecturerName());
        assertEquals("Software Engineering", lecturer.getDepartment());
    }

    @Test
    void testSettersAndGetters() {
        Lecturer lecturer = new Lecturer();

        lecturer.setLecturerId(2);
        lecturer.setLecturerName("Mr. Fernando");
        lecturer.setDepartment("Computer Science");

        assertEquals(2, lecturer.getLecturerId());
        assertEquals("Mr. Fernando", lecturer.getLecturerName());
        assertEquals("Computer Science", lecturer.getDepartment());
    }
}
