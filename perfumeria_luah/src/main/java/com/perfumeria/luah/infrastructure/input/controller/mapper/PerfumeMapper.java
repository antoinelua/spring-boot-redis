package com.perfumeria.luah.infrastructure.input.controller.mapper;


import com.perfumeria.luah.domain.Perfume;
import com.perfumeria.luah.infrastructure.input.controller.dto.PerfumeRequest;
import com.perfumeria.luah.infrastructure.input.controller.dto.PerfumeResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PerfumeMapper {

    // De DTO (Entrada) a Dominio
    public Perfume toDomain(PerfumeRequest request) {
        return new Perfume(null, request.getNombre(), request.getMarca(), request.getPrecio());
    }

    // De Dominio a DTO (Salida)
    public PerfumeResponse toResponse(Perfume domain) {
        PerfumeResponse response = new PerfumeResponse();
        response.setId(domain.getId());
        response.setNombre(domain.getNombre());
        response.setMarca(domain.getMarca());
        response.setPrecio(domain.getPrecio());
        return response;
    }

    // Lista de Dominios a Lista de DTOs
    public List<PerfumeResponse> toResponseList(List<Perfume> domainList) {
        return domainList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}