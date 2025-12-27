package com.perfumeria.luah.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.perfumeria.luah.entity.PerfumeEntity;

@Repository
public interface PerfumeJpaRepository extends JpaRepository<PerfumeEntity, Long> {
}