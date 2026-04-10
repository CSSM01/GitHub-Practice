package com.practice.githubpractice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Saludo")

public class HelloWorldController {
    @GetMapping("/Saludo/Silva1")
    public String silva1(){
        return "Hola Silva1";
    }
}
