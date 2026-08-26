package com.protekto.persistenciametricas.controller;

import com.protekto.persistenciametricas.entity.Equipo;
import com.protekto.persistenciametricas.entity.RegistroMetrica;
import com.protekto.persistenciametricas.service.MetricaService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persistencia")
public class MetricaController {

    @Autowired
    private MetricaService metricaService;

    // ─── Escritura ────────────────────────────────────────────────────────────

    @PostMapping("/guardar")
    public ResponseEntity<String> guardarMetrica(@RequestBody ReporteRequestDTO reporte) {
        try {
            metricaService.guardarReporte(reporte.getEquipo(), reporte.getMetricas());
            return ResponseEntity.ok("✅ Métrica y equipo guardados con éxito en la base de datos.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("❌ Error al guardar: " + e.getMessage());
        }
    }

    // ─── Lectura — Dashboard ──────────────────────────────────────────────────

    /**
     * GET /api/persistencia/equipos
     * Retorna la lista completa de equipos registrados.
     */
    @GetMapping("/equipos")
    public ResponseEntity<List<Equipo>> obtenerEquipos() {
        return ResponseEntity.ok(metricaService.obtenerTodosLosEquipos());
    }

    /**
     * GET /api/persistencia/equipos/{id}/metricas?limite=20
     * Retorna las últimas N métricas de un equipo (por defecto 20).
     */
    @GetMapping("/equipos/{id}/metricas")
    public ResponseEntity<List<RegistroMetrica>> obtenerMetricasEquipo(
            @PathVariable Integer id,
            @RequestParam(defaultValue = "20") int limite) {
        return ResponseEntity.ok(metricaService.obtenerUltimasMetricas(id, limite));
    }
}

// ─── DTO contenedor para el endpoint de escritura ────────────────────────────
@Data
class ReporteRequestDTO {
    private Equipo equipo;
    private RegistroMetrica metricas;
}