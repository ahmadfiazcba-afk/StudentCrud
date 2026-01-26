package com.Assignment.StudentCrud.repository;


import com.Assignment.StudentCrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Integer> {
}


