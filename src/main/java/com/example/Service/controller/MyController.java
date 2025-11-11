package com.example.Service.controller;

import com.example.Service.service.MyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    private final MyService myService;

    public MyController(MyService myService) {
        this.myService = myService;
        System.out.println("MyController constructor has been called");
    }

    @GetMapping("/")
    public String home() {
        return "Weldcome to my Spring Boot app!";

    }

    @GetMapping("/getName")
    public String getName() {
        return myService.getName();

    }
}