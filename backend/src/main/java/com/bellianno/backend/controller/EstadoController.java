package com.bellianno.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EstadoController {

    @GetMapping("/estado")
    public Map<String, Object> estado() {
        return Map.of(
                "aplicacion", "Bellianno",
                "estado", "OK",
                "fecha", LocalDateTime.now().toString()
        );
    }
}
