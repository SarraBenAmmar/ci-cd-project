package com.test.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        // BUG VOLONTAIRE pour SonarQube
        String str = null;
        return str.length() + "";
    }

    @GetMapping("/message")
    public String message() {
        return "Bienvenue sur mon API Java!";
    }
}
