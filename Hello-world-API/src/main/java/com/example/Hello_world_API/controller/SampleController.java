package com.example.Hello_world_API.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
//    @GetMapping("/hello")
//    public String hello(){
//        return "Hello world";
//    }

    @GetMapping("/user")
    public User getUser(){
        return new User("john","male");
    }
}
