package com.example.springboot_jwt_security.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class UserController {

    @GetMapping("/welcome")
    public String adminWelcome() {
        return "Welcome Admin — Access granted!";
    }
}
