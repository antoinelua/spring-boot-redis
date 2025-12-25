package com.perfumeria.luah.infrastructure.output.persistence;

import com.perfumeria.luah.domain.Perfume;
import com.perfumeria.luah.domain.PerfumeRepositoryPort;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Primary // Usa este adaptador, no el de memoria
public class PostgresPerfumeRepositoryAdapter implements PerfumeRepositoryPort {

    private final PerfumeJpaRepository jpaRepository;

    public PostgresPerfumeRepositoryAdapter(PerfumeJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Perfume save(Perfume perfume) {
        // 1. Convertir Dominio -> Entidad
        PerfumeEntity entity = new PerfumeEntity();
        entity.setId(perfume.getId());
        entity.setNombre(perfume.getNombre());
        entity.setMarca(perfume.getMarca());
        entity.setPrecio(perfume.getPrecio());

        // 2. Guardar en BD usando JPA
        PerfumeEntity savedEntity = jpaRepository.save(entity);

        // 3. Convertir Entidad guardada -> Dominio
        return new Perfume(savedEntity.getId(), savedEntity.getNombre(), savedEntity.getMarca(), savedEntity.getPrecio());
    }

    @Override
    public Optional<Perfume> findById(Long id) {
        // Buscamos la entidad y si existe, la convertimos a Dominio
        return jpaRepository.findById(id)
                .map(entity -> new Perfume(entity.getId(), entity.getNombre(), entity.getMarca(), entity.getPrecio()));
    }

    @Override
    public List<Perfume> findAll() {
        // Convertimos la lista de Entidades a lista de Dominios
        return jpaRepository.findAll().stream()
                .map(entity -> new Perfume(entity.getId(), entity.getNombre(), entity.getMarca(), entity.getPrecio()))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}