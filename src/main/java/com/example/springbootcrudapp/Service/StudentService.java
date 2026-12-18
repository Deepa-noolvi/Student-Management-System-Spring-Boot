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
    public void updateStd(int oldRoll, Student st) {

    Student existing = stdRepo.findById(oldRoll).orElse(null);

    if (existing != null) {

        if (oldRoll != st.getRoll()) {

            if (stdRepo.existsById(st.getRoll())) {
                System.out.println("New roll number already exists");
                return;
            }

            stdRepo.delete(existing);
            stdRepo.save(st);

        } else {

            existing.setName(st.getName());
            existing.setAge(st.getAge());
            existing.setEmail(st.getEmail());

            stdRepo.save(existing);
        }

    } else {
        System.out.println("Student not found");
    }
}
    
    public void  deleteStudent(int roll){
        stdRepo.deleteById(roll);
    }
    public Student getStudentByEmail(String email){
       Student st = stdRepo.findByEmail(email);
       return st;
    }
}
