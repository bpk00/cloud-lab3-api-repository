
package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testDefaultConstructor() {
        Student student = new Student();

        assertEquals(0, student.getId());
        assertNull(student.getName());
        assertNull(student.getCourse());
    }

    @Test
    void testParameterizedConstructor() {
        Student student = new Student(1, "John", "Software Engineering");

        assertEquals(1, student.getId());
        assertEquals("John", student.getName());
        assertEquals("Software Engineering", student.getCourse());
    }

    @Test
    void testSettersAndGetters() {
        Student student = new Student();

        student.setId(2);
        student.setName("Peter");
        student.setCourse("Computer Science");

        assertEquals(2, student.getId());
        assertEquals("Peter", student.getName());
        assertEquals("Computer Science", student.getCourse());
    }
}
