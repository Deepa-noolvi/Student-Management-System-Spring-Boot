package com.example.springbootcrudapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springbootcrudapp.Entity.Student;
import com.example.springbootcrudapp.Repository.StudentRepo;

@Service
public class StudentService {
    @Autowired
    StudentRepo stdRepo;
    public void createStudent(Student st) {
        stdRepo.save(st);
    }
    public Student getStudent(int roll) {
        Student st = stdRepo.findById(roll).orElse(null);
        return st;
    }

}
