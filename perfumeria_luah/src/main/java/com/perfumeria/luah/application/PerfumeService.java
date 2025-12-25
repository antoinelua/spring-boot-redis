package com.perfumeria.luah.application;

import com.perfumeria.luah.domain.Perfume;
import com.perfumeria.luah.domain.PerfumeRepositoryPort;
import com.perfumeria.luah.domain.exception.PerfumeNotFoundException;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Caching;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfumeService {

    private final PerfumeRepositoryPort perfumeRepositoryPort;

    public PerfumeService(PerfumeRepositoryPort perfumeRepositoryPort) {
        this.perfumeRepositoryPort = perfumeRepositoryPort;
    }

    // CREAR
    @Caching(evict = {
            @CacheEvict(value = "perfumes", allEntries = true) // Borramos la lista porque hay uno nuevo
    })
    public Perfume crearPerfume(Perfume perfume) {
        return perfumeRepositoryPort.save(perfume);
    }

    // LEER TODOS
    @Cacheable(value = "perfumes") 
    public List<Perfume> obtenerTodos() {
        System.out.println("--> Buscando lista completa en PostgreSQL...");
        return perfumeRepositoryPort.findAll();
    }

    // LEER UNO
    @Cacheable(value = "perfume", key = "#id")
    public Perfume obtenerPorId(Long id) {
        System.out.println("--> Buscando ID " + id + " en PostgreSQL...");
        return perfumeRepositoryPort.findById(id)
                .orElseThrow(() -> new PerfumeNotFoundException(id));
    }

    // ACTUALIZAR
    @Caching(
        put = { 
            @CachePut(value = "perfume", key = "#id") // Actualiza SOLO este ID en Redis con el nuevo valor
        },
        evict = { 
            @CacheEvict(value = "perfumes", allEntries = true) // Lamentablemente, la lista general ya no es válida, hay que borrarla
        }
    )
    public Perfume actualizarPerfume(Long id, Perfume perfumeActualizado) {
        Perfume perfumeExistente = obtenerPorId(id);
        perfumeExistente.setNombre(perfumeActualizado.getNombre());
        perfumeExistente.setMarca(perfumeActualizado.getMarca());
        perfumeExistente.setPrecio(perfumeActualizado.getPrecio());
        return perfumeRepositoryPort.save(perfumeExistente);
    }

    // ELIMINAR
    @Caching(evict = {
            @CacheEvict(value = "perfume", key = "#id"), // Borra SOLO este ID específico de Redis
            @CacheEvict(value = "perfumes", allEntries = true) // Borra la lista general
    })
    public void eliminarPerfume(Long id) {
        // Validamos que exista antes de eliminar
        obtenerPorId(id);
        perfumeRepositoryPort.deleteById(id);
    }
}