package com.perfumeria.luah.controller;

import com.perfumeria.luah.dto.PerfumeRequest;
import com.perfumeria.luah.dto.PerfumeResponse;
import com.perfumeria.luah.service.PerfumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
@Tag(name = "Perfumes", description = "Endpoints para la gestión de perfumes")
public class PerfumeController {

    private final PerfumeService perfumeService;

    public PerfumeController(PerfumeService perfumeService) {
        this.perfumeService = perfumeService;
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo perfume", description = "Guarda un perfume validando los datos de entrada.")
    public PerfumeResponse crear(@Valid @RequestBody PerfumeRequest request) {
        return perfumeService.crearPerfume(request);
    }

    @GetMapping
    @Operation(summary = "Listar todos los perfumes", description = "Obtiene la lista completa de perfumes disponibles.")
    public List<PerfumeResponse> listar() {
        return perfumeService.obtenerTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener perfume por ID", description = "Busca un perfume específico por su identificador único.")
    public PerfumeResponse obtener(@PathVariable Long id) {
        return perfumeService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar perfume", description = "Actualiza los datos de un perfume existente.")
    public PerfumeResponse actualizar(@PathVariable Long id, @Valid @RequestBody PerfumeRequest request) {
        return perfumeService.actualizarPerfume(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar perfume", description = "Elimina un perfume de la base de datos y limpia la caché.")
    public void eliminar(@PathVariable Long id) {
        perfumeService.eliminarPerfume(id);
    }
}