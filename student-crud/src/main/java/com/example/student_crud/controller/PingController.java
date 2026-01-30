package com.example.student_crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class PingController {

    // Truy cập: http://localhost:8080/ping
    @GetMapping("/ping")
    public String ping() {
        return "ok";
    }
}