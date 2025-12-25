package com.perfumeria.luah.infrastructure.input.controller.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder // Patrón Builder para crear objetos fácilmente
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private Map<String, String> validations; // Para errores de campos específicos
}