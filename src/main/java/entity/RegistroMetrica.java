package com.protekto.persistenciametricas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Registro_Metrica")
public class RegistroMetrica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Metrica")
    private Integer idMetrica;

    // Esta es la unión con la tabla Equipo usando el ID numérico
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Id_Equipo", nullable = false)
    private Equipo equipo;

    @Column(name = "UsoCPU")
    private Double usoCPU;

    @Column(name = "UsoRAM")
    private Double usoRAM;

    @Column(name = "UsoDisco")
    private Double usoDisco;

    @Column(name = "TemperaturaCPU")
    private Double temperaturaCPU;

    @Column(name = "FechaRegistro")
    private LocalDateTime fechaRegistro;
}