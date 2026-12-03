package com.example.pro;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class runclass {
@GetMapping("/hello")
    public String helloWorld(){

        return "Hello world!!";
    }
    @GetMapping("/good")
    public String goodMorning(){

    return "very good morning!!!!" ;
    }
@GetMapping("/namaste")
    public String namasteJava(){

    return "namaste java welcome";
}
;}
