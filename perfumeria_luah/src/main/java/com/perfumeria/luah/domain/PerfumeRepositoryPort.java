package com.perfumeria.luah.domain;

import java.util.List;
import java.util.Optional;

public interface PerfumeRepositoryPort {
    Perfume save(Perfume perfume);
    Optional<Perfume> findById(Long id);
    List<Perfume> findAll();
    void deleteById(Long id);
}