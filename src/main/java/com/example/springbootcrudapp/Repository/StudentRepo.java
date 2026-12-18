package com.example.springbootcrudapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springbootcrudapp.Entity.Student;
import java.util.List;


public interface StudentRepo extends JpaRepository<Student, Integer>{
    Student  findByEmail(String email);
}
