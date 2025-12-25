package com.perfumeria.luah.infrastructure.input.controller.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class PerfumeResponse implements Serializable {
    private Long id;
    private String nombre;
    private String marca;
    private Double precio;
}