
package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/lecturers")
public class LecturerController {

    private List<Lecturer> lecturers = new ArrayList<>();

    // Display all lecturers
    @GetMapping
    public List<Lecturer> getLecturers() {
        return lecturers;
    }

    // Add lecturer
    @PostMapping
    public String addLecturer(@RequestBody Lecturer lecturer) {
        lecturers.add(lecturer);
        return "Lecturer added successfully!";
    }

    // Delete lecturer
    @DeleteMapping("/{id}")
    public String deleteLecturer(@PathVariable int id) {

        boolean removed = lecturers.removeIf(
            lecturer -> lecturer.getLecturerId() == id
        );

        if (removed) {
            return "Lecturer deleted successfully!";
        }

        return "Lecturer not found!";
    }

    // Get lecturer by ID
    @GetMapping("/{id}")
    public Lecturer getLecturer(@PathVariable int id) {

        return lecturers.stream()
                .filter(lecturer -> lecturer.getLecturerId() == id)
                .findFirst()
                .orElse(null);
    }
}

