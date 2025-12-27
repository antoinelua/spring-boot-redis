package com.perfumeria.luah.exception;

public class PerfumeNotFoundException extends RuntimeException {
    public PerfumeNotFoundException(Long id) {
        super("No se encontró el perfume con el ID: " + id);
    }
}