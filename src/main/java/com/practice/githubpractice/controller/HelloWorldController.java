package com.practice.githubpractice.controller;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Hello")

public class HelloWorldController {
    @GetMapping("/Saludo")
    public String helloWorld(){
        return "Hello World";
    }

    @GetMapping("/Saludo/Silva")
    public String silva(){
        return "Hola Silva";
    }
}
