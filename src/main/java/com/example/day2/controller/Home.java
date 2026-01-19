package com.example.day2.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class Home {
    @GetMapping("/about")
    public String about(){
        return "this is about page";
    }
}
