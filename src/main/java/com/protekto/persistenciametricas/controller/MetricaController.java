package com.protekto.persistenciametricas.controller;

import com.protekto.persistenciametricas.entity.Equipo;
import com.protekto.persistenciametricas.entity.RegistroMetrica;
import com.protekto.persistenciametricas.service.MetricaService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persistencia")
public class MetricaController {

    @Autowired
    private MetricaService metricaService;

    @PostMapping("/guardar")
    public ResponseEntity<String> guardarMetrica(@RequestBody ReporteRequestDTO reporte) {
        try {
            metricaService.guardarReporte(reporte.getEquipo(), reporte.getMetricas());
            return ResponseEntity.ok("✅ Métrica y equipo guardados con éxito en la base de datos.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("❌ Error al guardar: " + e.getMessage());
        }
    }
}

// Clase DTO contenedora para recibir los datos limpios en el endpoint
@Data
class ReporteRequestDTO {
    private Equipo equipo;
    private RegistroMetrica metricas;
}