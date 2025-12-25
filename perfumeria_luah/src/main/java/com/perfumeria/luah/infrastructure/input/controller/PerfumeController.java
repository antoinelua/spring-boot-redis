package com.perfumeria.luah.infrastructure.input.controller;

import com.perfumeria.luah.application.PerfumeService;
import com.perfumeria.luah.domain.Perfume;
import com.perfumeria.luah.infrastructure.input.controller.dto.PerfumeRequest;
import com.perfumeria.luah.infrastructure.input.controller.dto.PerfumeResponse;
import com.perfumeria.luah.infrastructure.input.controller.mapper.PerfumeMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
@Tag(name = "Perfume Controller", description = "Endpoints para gestionar perfumes")
public class PerfumeController {

    private final PerfumeService perfumeService;
    private final PerfumeMapper mapper; // Nuevo inyectable

    public PerfumeController(PerfumeService perfumeService, PerfumeMapper mapper) {
        this.perfumeService = perfumeService;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo perfume", description = "Recibe un perfume y lo guarda en la base de datos")
    public PerfumeResponse crear(@Valid @RequestBody PerfumeRequest request) { // <--- @Valid activa las reglas
        // 1. Convertir Request DTO -> Dominio
        Perfume perfumeDomain = mapper.toDomain(request);
        
        // 2. Llamar al servicio
        Perfume perfumeGuardado = perfumeService.crearPerfume(perfumeDomain);
        
        // 3. Convertir Dominio -> Response DTO
        return mapper.toResponse(perfumeGuardado);
    }

    @GetMapping
    @Operation(summary = "Listar todos los perfumes", description = "Devuelve una lista con todos los perfumes disponibles")
    public List<PerfumeResponse> listar() {
        List<Perfume> perfumes = perfumeService.obtenerTodos();
        return mapper.toResponseList(perfumes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un perfume por ID", description = "Recibe un ID y devuelve el perfume correspondiente")
    public PerfumeResponse obtener(@PathVariable Long id) {
        Perfume perfume = perfumeService.obtenerPorId(id);
        return mapper.toResponse(perfume);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un perfume", description = "Recibe un ID y los datos actualizados del perfume")
    public PerfumeResponse actualizar(@PathVariable Long id, @Valid @RequestBody PerfumeRequest request) {
        Perfume perfumeDomain = mapper.toDomain(request);
        Perfume perfumeActualizado = perfumeService.actualizarPerfume(id, perfumeDomain);
        return mapper.toResponse(perfumeActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un perfume", description = "Recibe un ID y elimina el perfume correspondiente")
    public void eliminar(@PathVariable Long id) {
        perfumeService.eliminarPerfume(id);
    }
}