package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class appController {

    @GetMapping("/")
    public String index() {
        return "index"; // src/main/resources/templates/index.html を表示
    }
    
    @GetMapping("/schedule")
    public String schedule() {
        return "schedule";
    }
}
