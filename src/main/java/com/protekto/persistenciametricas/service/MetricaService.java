package com.protekto.persistenciametricas.service;

import com.protekto.persistenciametricas.entity.Equipo;
import com.protekto.persistenciametricas.entity.RegistroMetrica;
import com.protekto.persistenciametricas.repository.EquipoRepository;
import com.protekto.persistenciametricas.repository.RegistroMetricaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MetricaService {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private RegistroMetricaRepository metricaRepository;

    public void guardarReporte(Equipo equipoNuevo, RegistroMetrica metricaNueva) {
        // 1. Verificar si el equipo ya existe por su MAC
        Equipo equipoExistente = equipoRepository.findByMacPrincipal(equipoNuevo.getMacPrincipal())
                .orElse(null);

        if (equipoExistente == null) {
            // Si no existe, lo guardamos por primera vez
            equipoNuevo.setUltimaActualizacion(LocalDateTime.now());
            equipoExistente = equipoRepository.save(equipoNuevo);
        } else {
            // Si ya existe, actualizamos sus datos actuales
            equipoExistente.setNombreHost(equipoNuevo.getNombreHost());
            equipoExistente.setUsuarioActual(equipoNuevo.getUsuarioActual());
            equipoExistente.setIpActual(equipoNuevo.getIpActual());
            equipoExistente.setInternetConectado(equipoNuevo.getInternetConectado());
            equipoExistente.setUltimaActualizacion(LocalDateTime.now());
            equipoRepository.save(equipoExistente);
        }

        // 2. Asociar y guardar la métrica nueva
        metricaNueva.setEquipo(equipoExistente);
        metricaNueva.setFechaRegistro(LocalDateTime.now());
        metricaRepository.save(metricaNueva);
    }

    // --- Métodos de lectura para el Dashboard ---

    /** Retorna la lista completa de equipos registrados. */
    public List<Equipo> obtenerTodosLosEquipos() {
        return equipoRepository.findAll();
    }

    /**
     * Retorna las últimas {@code limite} métricas de un equipo,
     * ordenadas de más reciente a más antigua.
     */
    public List<RegistroMetrica> obtenerUltimasMetricas(Integer idEquipo, int limite) {
        return metricaRepository.findByEquipo_IdEquipoOrderByFechaRegistroDesc(
                idEquipo, PageRequest.of(0, limite));
    }
}

