package com.example.taskmanager.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> body = Map.of(
                "application", "Task Manager REST API",
                "status", "running",
                "endpoints", Map.of(
                        "tasks", "/tasks",
                        "h2Console", "/h2-console"));
        return ResponseEntity.ok(body);
    }
}
