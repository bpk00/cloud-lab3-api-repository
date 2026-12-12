
package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentControllerTest {

    private StudentController controller;

    @BeforeEach
    void setUp() {
        controller = new StudentController();
    }

    @Test
    void testGetStudentsInitiallyEmpty() {
        assertTrue(controller.getStudents().isEmpty());
    }

    @Test
    void testAddStudent() {
        Student student = new Student(1, "John", "Software Engineering");

        String result = controller.addStudent(student);

        assertEquals("Student added successfully!", result);
        assertEquals(1, controller.getStudents().size());
        assertEquals("John", controller.getStudents().get(0).getName());
    }

    @Test
    void testGetStudentById() {
        Student student = new Student(1, "John", "Software Engineering");
        controller.addStudent(student);

        Student result = controller.getStudent(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("John", result.getName());
    }

    @Test
    void testGetStudentByInvalidId() {
        assertNull(controller.getStudent(99));
    }

    @Test
    void testDeleteStudentSuccessfully() {
        Student student = new Student(1, "John", "Software Engineering");
        controller.addStudent(student);

        String result = controller.deleteStudent(1);

        assertEquals("Student deleted successfully!", result);
        assertTrue(controller.getStudents().isEmpty());
    }

    @Test
    void testDeleteStudentNotFound() {
        String result = controller.deleteStudent(99);

        assertEquals("Student not found!", result);
    }
}

