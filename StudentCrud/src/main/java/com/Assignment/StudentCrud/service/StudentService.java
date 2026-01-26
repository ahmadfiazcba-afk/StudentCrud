package com.Assignment.StudentCrud.service;

import com.Assignment.StudentCrud.entity.Student;
import com.Assignment.StudentCrud.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {


    private final StudentRepository repo;

//    public StudentService(StudentRepository repo) {
//        this.repo = repo;
//    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentByRollNo(int rollNo) {
        return repo.findById(rollNo).orElse(null);
    }

    public Student updateStudent(int rollNo, Student student) {
        Student existing = repo.findById(rollNo).orElse(null);

        if (existing != null) {
            existing.setName(student.getName());
            existing.setAge(student.getAge());
            existing.setClassName(student.getClassName());
            existing.setEmail(student.getEmail());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteStudent(int rollNo) {
        repo.deleteById(rollNo);
    }
}
