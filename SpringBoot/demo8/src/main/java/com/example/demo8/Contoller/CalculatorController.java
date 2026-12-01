package com.example.demo8.Contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class CalculatorController {
    @GetMapping("/calculator/add")
    public String add(
            @RequestParam int a,
            @RequestParam int b) {

        int sum = a + b;

        return "Sum: " + sum;
    }
     @GetMapping("/calculator/mul")
    public String mul(
            @RequestParam int a,
            @RequestParam int b) {

        int mul = a * b;

        return "mul: " + mul;
    }
}

        
