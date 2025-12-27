package com.perfumeria.luah.mapper;

import com.perfumeria.luah.dto.PerfumeRequest;
import com.perfumeria.luah.dto.PerfumeResponse;
import com.perfumeria.luah.entity.PerfumeEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PerfumeMapper {

    // De Request (DTO) -> Entity (Base de Datos)
    public PerfumeEntity toEntity(PerfumeRequest request) {
        PerfumeEntity entity = new PerfumeEntity();
        entity.setNombre(request.getNombre());
        entity.setMarca(request.getMarca());
        entity.setPrecio(request.getPrecio());
        // El ID es null porque se genera al guardar
        return entity;
    }

    // De Entity (Base de Datos) -> Response (DTO)
    public PerfumeResponse toResponse(PerfumeEntity entity) {
        PerfumeResponse response = new PerfumeResponse();
        response.setId(entity.getId());
        response.setNombre(entity.getNombre());
        response.setMarca(entity.getMarca());
        response.setPrecio(entity.getPrecio());
        return response;
    }

    public List<PerfumeResponse> toResponseList(List<PerfumeEntity> entityList) {
        return entityList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}