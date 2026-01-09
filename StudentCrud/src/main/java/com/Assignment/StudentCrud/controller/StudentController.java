package com.Assignment.StudentCrud.controller;

import com.Assignment.StudentCrud.entity.Student;
import com.Assignment.StudentCrud.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }


    @GetMapping("/{rollNo}")
    public Student getStudent(@PathVariable int rollNo) {
        return service.getStudentByRollNo(rollNo);
    }

    @PutMapping("/{rollNo}")
    public Student updateStudent(
            @PathVariable int rollNo,
            @RequestBody Student student) {
        return service.updateStudent(rollNo, student);
    }

    @DeleteMapping("/{rollNo}")
    public String deleteStudent(@PathVariable int rollNo) {
        service.deleteStudent(rollNo);
        return "Student deleted successfully";
    }
}
