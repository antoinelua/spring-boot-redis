package com.perfumeria.luah.service;

import com.perfumeria.luah.dto.PerfumeRequest;
import com.perfumeria.luah.dto.PerfumeResponse;
import com.perfumeria.luah.entity.PerfumeEntity;
import com.perfumeria.luah.exception.PerfumeNotFoundException;
import com.perfumeria.luah.mapper.PerfumeMapper;
import com.perfumeria.luah.repository.PerfumeJpaRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfumeService {

    private final PerfumeJpaRepository repository;
    private final PerfumeMapper mapper;

    public PerfumeService(PerfumeJpaRepository repository, PerfumeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Caching(evict = { @CacheEvict(value = "perfumes", allEntries = true) })
    public PerfumeResponse crearPerfume(PerfumeRequest request) {
        // 1. Convertir DTO a Entity
        PerfumeEntity entity = mapper.toEntity(request);
        // 2. Guardar
        PerfumeEntity guardado = repository.save(entity);
        // 3. Convertir a Response
        return mapper.toResponse(guardado);
    }

    @Cacheable(value = "perfumes")
    public List<PerfumeResponse> obtenerTodos() {
        System.out.println("--> Buscando lista completa en PostgreSQL...");
        
        List<PerfumeEntity> entities = repository.findAll();
        return mapper.toResponseList(entities);
    }

    @Cacheable(value = "perfume", key = "#id")
    public PerfumeResponse obtenerPorId(Long id) {
        System.out.println("--> Buscando perfume por ID " + id + " en PostgreSQL...");

        PerfumeEntity entity = repository.findById(id)
                .orElseThrow(() -> new PerfumeNotFoundException(id));
        return mapper.toResponse(entity);
    }

    // Actualiza y actualiza la caché
    @CachePut(value = "perfume", key = "#id")
    public PerfumeResponse actualizarPerfume(Long id, PerfumeRequest request) {
        PerfumeEntity existente = repository.findById(id)
                .orElseThrow(() -> new PerfumeNotFoundException(id));

        existente.setNombre(request.getNombre());
        existente.setMarca(request.getMarca());
        existente.setPrecio(request.getPrecio());

        PerfumeEntity actualizado = repository.save(existente);
        return mapper.toResponse(actualizado);
    }

    // Elimina y limpia la caché
    @Caching(evict = {
            @CacheEvict(value = "perfume", key = "#id"),
            @CacheEvict(value = "perfumes", allEntries = true)
    })
    public void eliminarPerfume(Long id) {
        if (!repository.existsById(id)) {
            throw new PerfumeNotFoundException(id);
        }
        repository.deleteById(id);
    }
}