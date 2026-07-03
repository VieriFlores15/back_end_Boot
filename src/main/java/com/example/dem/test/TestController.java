package com.example.dem.test;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/v1/test")
public class TestController {
    @GetMapping
    public String holamundo() {
        return "Hola mundo desde Spring boot";
    }
    
    
}
