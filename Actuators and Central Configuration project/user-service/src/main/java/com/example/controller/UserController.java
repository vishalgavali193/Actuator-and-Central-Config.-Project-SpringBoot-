package com.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Value("${custom.message}")
    private String serviceMessage;

    @Value("${message}")
    private String globalMessage;

    @GetMapping("/users")
    public String getUsers() {
        return "Users API → " + serviceMessage + " | " + globalMessage;
    }
}