package com.protekto.persistenciametricas.repository;

import com.protekto.persistenciametricas.entity.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
    // Buscar un equipo por su dirección MAC principal
    Optional<Equipo> findByMacPrincipal(String macPrincipal);
}
