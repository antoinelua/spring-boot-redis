package com.perfumeria.luah.infrastructure.output.persistence;

import com.perfumeria.luah.domain.Perfume;
import com.perfumeria.luah.domain.PerfumeRepositoryPort;
// import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

// @Repository 
public class InMemoryPerfumeRepositoryAdapter implements PerfumeRepositoryPort {

    private final Map<Long, Perfume> baseDeDatosSimulada = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Perfume save(Perfume perfume) {
        if (perfume.getId() == null) {
            perfume.setId(idGenerator.getAndIncrement());
        }
        baseDeDatosSimulada.put(perfume.getId(), perfume);
        return perfume;
    }

    @Override
    public Optional<Perfume> findById(Long id) {
        return Optional.ofNullable(baseDeDatosSimulada.get(id));
    }

    @Override
    public List<Perfume> findAll() {
        return new ArrayList<>(baseDeDatosSimulada.values());
    }

    @Override
    public void deleteById(Long id) {
        baseDeDatosSimulada.remove(id);
    }
}