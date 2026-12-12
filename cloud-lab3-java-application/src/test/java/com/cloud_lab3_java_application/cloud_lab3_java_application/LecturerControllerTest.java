
package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LecturerControllerTest {

    private LecturerController controller;

    @BeforeEach
    void setUp() {
        controller = new LecturerController();
    }

    @Test
    void testGetLecturersInitiallyEmpty() {
        assertTrue(controller.getLecturers().isEmpty());
    }

    @Test
    void testAddLecturer() {
        Lecturer lecturer = new Lecturer(
                1, "Mr. Silva", "Software Engineering"
        );

        String result = controller.addLecturer(lecturer);

        assertEquals("Lecturer added successfully!", result);
        assertEquals(1, controller.getLecturers().size());
        assertEquals(
                "Mr. Silva",
                controller.getLecturers().get(0).getLecturerName()
        );
    }

    @Test
    void testGetLecturerById() {
        Lecturer lecturer = new Lecturer(
                1, "Mr. Silva", "Software Engineering"
        );

        controller.addLecturer(lecturer);

        Lecturer result = controller.getLecturer(1);

        assertNotNull(result);
        assertEquals(1, result.getLecturerId());
        assertEquals("Mr. Silva", result.getLecturerName());
    }

    @Test
    void testGetLecturerByInvalidId() {
        assertNull(controller.getLecturer(99));
    }

    @Test
    void testDeleteLecturerSuccessfully() {
        Lecturer lecturer = new Lecturer(
                1, "Mr. Silva", "Software Engineering"
        );

        controller.addLecturer(lecturer);

        String result = controller.deleteLecturer(1);

        assertEquals("Lecturer deleted successfully!", result);
        assertTrue(controller.getLecturers().isEmpty());
    }

    @Test
    void testDeleteLecturerNotFound() {
        String result = controller.deleteLecturer(99);

        assertEquals("Lecturer not found!", result);
    }
}

