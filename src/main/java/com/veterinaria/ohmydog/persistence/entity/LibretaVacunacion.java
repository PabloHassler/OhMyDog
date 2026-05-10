package com.veterinaria.ohmydog.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "libretas_vacunaciones")
public class LibretaVacunacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_vacunacion", nullable = false)
    private Integer idVacunacion;

    @Column(name="id_perro", nullable = false)
    private Integer idPerro;

    private String marca;
    @Column(length = 2000)
    private String tipo;
    @Column(name="fecha")
    private LocalDate fecha;
    @Column(length = 3000)
    private String lote;
    private String dosis;
    private Boolean eliminado;

    @ManyToOne
    @JoinColumn(name = "id_perro", insertable = false, updatable = false)
    @JsonIgnore
    private Perro perro;
}
