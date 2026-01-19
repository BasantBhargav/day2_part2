
package com.example.day2.controller;
import com.example.day2.model.StudentModel;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
@RestController
public class Home {
    @GetMapping("/")
    public List<StudentModel> getStudent(){
        List<StudentModel> students=new ArrayList<>();
        students.add(new StudentModel(1, "Basant", "basant@gmail.com"));
        students.add(new StudentModel(2, "Rahul", "rahul@gmail.com"));
        students.add(new StudentModel(3, "Aman", "aman@gmail.com"));
        students.add(new StudentModel(4, "Neha", "neha@gmail.com"));
        students.add(new StudentModel(5, "Priya", "priya@gmail.com"));
        return students;
    }
}
