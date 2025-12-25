package com.perfumeria.luah.infrastructure.output.persistence;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "perfumes")
@Data
public class PerfumeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String marca;
    private Double precio;
}