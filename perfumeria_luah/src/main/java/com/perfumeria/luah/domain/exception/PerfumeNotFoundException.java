package com.perfumeria.luah.domain.exception;

public class PerfumeNotFoundException extends RuntimeException {
    public PerfumeNotFoundException(Long id) {
        super("No se encontró el perfume con el ID: " + id);
    }
}