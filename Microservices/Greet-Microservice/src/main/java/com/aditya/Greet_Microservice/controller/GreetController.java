package com.aditya.Greet_Microservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

    @GetMapping("/Greet")
    public String Greet(){
        return "Hello world";
    }
}
