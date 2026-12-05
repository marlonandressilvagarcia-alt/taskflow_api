package com.taskflow.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/health")
public class HealthCheckController {
    @GetMapping
    public Map<String, Object> healthCheck() {
        String mensaje = "Saquen Cars 4";
        return Map.of(
                "status", "UP",
                "message", "Taskflow API",
                "timestap", LocalDateTime.now()
        );
    }
    @GetMapping ("/mensaje")
    public String mostrarMensaje(){
        return "Saquen Cars 4";
    }
}

