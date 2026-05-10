package com.veterinaria.ohmydog.persistence.entity;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historiales_medicos")
@IdClass(PerroHistorial.class)

public class HistorialMedico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_historial", nullable = false)
    private Integer idHistorial;

    @Column(name="id_perro", insertable = false, updatable = false)
    private Integer idPerro;

    @Column(name="id_vacunacion")
    private Integer idVacunacion;

    private String motivo;

    @Column(length = 2000)
    private String consulta;

    private LocalDate fecha;
/*
    @ManyToOne()
    @JoinColumns({
            @JoinColumn(name = "id_perro", referencedColumnName = "id_perro"),
            @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    })
    private Perro perro;
*/
    @OneToOne
    @JoinColumn(name = "id_vacunacion", referencedColumnName = "id_vacunacion", insertable = false, updatable = false)
    private LibretaVacunacion libretaVacunacion;
}
