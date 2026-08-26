package com.protekto.persistenciametricas.entity;

import jakarta.persistence.*;
import lombok.Data; // Asumiendo que usas Lombok para los Getters y Setters

@Data // Si no usas Lombok, recuerda generar los getters y setters manualmente
@Entity
@Table(name = "equipo")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Integer idEquipo;

    @Column(name = "mac_principal", length = 17)
    private String macPrincipal;

    @Column(name = "nombre_host", length = 100)
    private String nombreHost;

    @Column(name = "ipactual", length = 15)
    private String ipActual;

    @Column(name = "internet_conectado")
    private Boolean internetConectado;

    @Column(name = "motherboard", length = 150)
    private String motherboard;

    @Column(name = "cpu", length = 150)
    private String cpu;

    @Column(name = "gpu", length = 150)
    private String gpu;

    @Column(name = "ramtotalgb")
    private Double ramTotalGB;

    @Column(name = "usuario_actual", length = 100)
    private String usuarioActual;

    @Column(name = "sistema_operativo", length = 100)
    private String sistemaOperativo;

    @Column(name = "version_sistema", length = 100)
    private String versionSistema;

    @Column(name = "ultima_actualizacion")
    private java.time.LocalDateTime ultimaActualizacion;
}