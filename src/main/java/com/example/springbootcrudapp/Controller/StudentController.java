package com.example.springbootcrudapp.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootcrudapp.Entity.Student;
import com.example.springbootcrudapp.Service.StudentService;

@RestController
public class StudentController {
    StudentService stdService;

    public StudentController(StudentService stdService) {
        this.stdService = stdService;
    }
    @PostMapping("/create")
    public String create(@RequestBody Student st) {
        stdService.createStudent(st);
        return "STUDENT IS CREATED";
    }
    @GetMapping("/get/{roll}")
    public Student get(@PathVariable int roll){
        Student st = stdService.getStudent(roll);
        return st;
    }
}
