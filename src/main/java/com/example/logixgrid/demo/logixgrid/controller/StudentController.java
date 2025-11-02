package com.example.logixgrid.demo.logixgrid.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.logixgrid.demo.logixgrid.dto.StudentDTO;
import com.example.logixgrid.demo.logixgrid.entity.Course;
import com.example.logixgrid.demo.logixgrid.service.StudentService;

@RestController
@RequestMapping("/std")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ✅ Create a new Student (with multiple Courses)
    @PostMapping("/s")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO dto) {
        StudentDTO savedDto = service.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }

    // ✅ Create a new Course (linked to an existing Student)
    @PostMapping("/c")
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        Course savedCourse = service.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
    }
}
