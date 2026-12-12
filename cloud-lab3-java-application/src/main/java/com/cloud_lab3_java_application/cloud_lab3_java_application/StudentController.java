package com.cloud_lab3_java_application.cloud_lab3_java_application;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    // Display all students
    @GetMapping
    public List<Student> getStudents() {
        return students;
    }

    // Add student
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        students.add(student);
        return "Student added successfully!";
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        boolean removed = students.removeIf(
            student -> student.getId() == id
        );

        if (removed) {
            return "Student deleted successfully!";
        }

        return "Student not found!";
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
