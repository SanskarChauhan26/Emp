package com.example.employee_management_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")    
    public String home() {
        return "Welcome to the Employee Management API!";
    }
}
