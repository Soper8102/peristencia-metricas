package com.protekto.persistenciametricas.service;

import com.protekto.persistenciametricas.entity.Equipo;
import com.protekto.persistenciametricas.entity.RegistroMetrica;
import com.protekto.persistenciametricas.repository.EquipoRepository;
import com.protekto.persistenciametricas.repository.RegistroMetricaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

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
}
