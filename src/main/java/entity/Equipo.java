package com.protekto.persistenciametricas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Equipo")
public class Equipo {

    // Ahora el ID numérico es la verdadera Llave Primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Equipo")
    private Integer idEquipo;

    @Column(name = "MacPrincipal", length = 17, nullable = false)
    private String macPrincipal;

    @Column(name = "NombreHost", length = 100, nullable = false)
    private String nombreHost;

    @Column(name = "UsuarioActual", length = 100)
    private String usuarioActual;

    @Column(name = "IPActual", length = 15)
    private String ipActual;

    @Column(name = "InternetConectado")
    private Boolean internetConectado;

    @Column(name = "Motherboard", length = 150)
    private String motherboard;

    // Ajustado a "CPU" según tu tabla
    @Column(name = "CPU", length = 150)
    private String cpu;

    @Column(name = "GPU", length = 150)
    private String gpu;

    @Column(name = "RAMTotalGB")
    private Double ramTotalGB;

    @Column(name = "SistemaOperativo", length = 100)
    private String sistemaOperativo;

    @Column(name = "VersionSistema", length = 100)
    private String versionSistema;

    // Mapeado exactamente como está escrito en tu SQL Server
    @Column(name = "UlitmaActualizacion")
    private LocalDateTime ultimaActualizacion;
}