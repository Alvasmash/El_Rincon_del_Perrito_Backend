package com.rinconperrito.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Controlador simple para que al abrir http://localhost:8080 en el navegador responda un mensaje claro en lugar de error
@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "estado", "Backend activo",
                "swagger", "http://localhost:8080/swagger-ui/index.html",
                "productos", "http://localhost:8080/api/products"
        );
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
