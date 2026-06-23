package com.restcontrollerdemo.demo.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restcontrollerdemo.demo.entity.Student;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> theStudents;

    // define @PostConstruct such that data load only ones at starting
    @PostConstruct
    private void loadData() {
        theStudents = new ArrayList<>();
        theStudents.add(new Student("Abhi", "Singh"));
        theStudents.add(new Student("Ravi", "Kumar"));
        theStudents.add(new Student("Mohan", "Raj"));
        theStudents.add(new Student("Aman", "Saini"));
        theStudents.add(new Student("Mohit", "Kapoor"));
    }

    // define endpoint for /students
    @GetMapping("/students")
    public List<Student> getStudents() {
        return theStudents;
    }

    // define endpoint for /students/{studentId} for single student return using @PathVariable
    @GetMapping("/students/{studentId}") 
    public Student getStudent(@PathVariable int studentId) {
        // throw exception if id not available
        if(studentId >= theStudents.size() || studentId < 0) {
            throw new StudentNotFoundException("Student ID not found: " + studentId);
        }
        return theStudents.get(studentId);
    }
}
