package com.example.day2.controller;
import com.example.day2.model.StudentModel;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student=new StudentModel(1,"basant","basant@gmail.com");
        return student;
    }
}
