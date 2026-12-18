package com.example.springbootcrudapp.Service;

import java.util.List;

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
    public List<Student> getAllStudent() {
        List<Student> stdList = stdRepo.findAll();
        return stdList;
    }
    public void updateStd(Student st) {
            stdRepo.save(st);
}
    
    public void  deleteStudent(int roll){
        stdRepo.deleteById(roll);
    }
    public Student getStudentByEmail(String email){
       Student st = stdRepo.findByEmail(email);
       return st;
    }
}
