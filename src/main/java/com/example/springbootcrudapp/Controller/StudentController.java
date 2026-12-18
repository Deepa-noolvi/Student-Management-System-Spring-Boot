package com.example.springbootcrudapp.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    @GetMapping("/getall")
    public List<Student> getAll(){
        return stdService.getAllStudent();
    }
    @PutMapping("/update/{roll}")
    public String update(@PathVariable int roll, @RequestBody Student st) {
    st.setRoll(roll);
    stdService.updateStd(st);
    return "Student is updated";
}

    @DeleteMapping("/delete/{roll}")
    public String delete(@PathVariable int roll) {
        stdService.deleteStudent(roll);
        return "student is deleted";
    }

    @GetMapping("/getmail/{email}")
        public Student getStudentByEmail(@PathVariable String email){
            return stdService.getStudentByEmail(email);
        }
    
}
