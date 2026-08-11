package com.protekto.persistenciametricas.repository;

import com.protekto.persistenciametricas.entity.RegistroMetrica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroMetricaRepository extends JpaRepository<RegistroMetrica, Integer> {
    // Hereda automáticamente métodos como save(), findAll(), findById(), etc.
}