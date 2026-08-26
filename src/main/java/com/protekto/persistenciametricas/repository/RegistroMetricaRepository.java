package com.protekto.persistenciametricas.repository;

import com.protekto.persistenciametricas.entity.RegistroMetrica;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistroMetricaRepository extends JpaRepository<RegistroMetrica, Integer> {
    // Hereda automáticamente métodos como save(), findAll(), findById(), etc.

    // Obtiene las últimas N métricas de un equipo específico, ordenadas por fecha descendente
    List<RegistroMetrica> findByEquipo_IdEquipoOrderByFechaRegistroDesc(Integer idEquipo, Pageable pageable);
}