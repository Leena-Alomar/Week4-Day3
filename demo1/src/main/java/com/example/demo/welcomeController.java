package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {
    @GetMapping("/name")
    public String name(){
        return "My Name is : Leena";
    }

    @GetMapping("/age")
    public String age(){
        return"My age is: 23";
    }

    @GetMapping("/check/status")
    public String status(){
        return"Everthing is Ok";
    }

    @GetMapping("/health")
    public String Health(){
        return" Health is up and running";
    }
    @GetMapping("/names")

    public String[] names(){
        String[] names={"leena","sara","noure"};
        return names;
    }

}
