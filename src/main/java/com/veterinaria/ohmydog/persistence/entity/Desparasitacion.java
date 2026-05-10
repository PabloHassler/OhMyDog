package com.veterinaria.ohmydog.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "desparasitaciones")
public class Desparasitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_vacunacion", nullable = false)
    private Integer idDesparasitacion;

    @Column(name="id_perro", nullable = false)
    private Integer idPerro;

    @Column(length = 3000)
    private String marca;
    private String dosis;
    private LocalDate fecha;
    private Boolean eliminado;

    @ManyToOne
    @JoinColumn(name = "id_perro", insertable = false, updatable = false)
    @JsonIgnore
    private Perro perro;
}
