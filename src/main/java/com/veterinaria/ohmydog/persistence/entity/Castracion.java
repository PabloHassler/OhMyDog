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
@Table(name = "castraciones")
public class Castracion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_castracion", nullable = false)
    private Integer idCastracion;

    @Column(name="id_perro", nullable = false)
    private Integer idPerro;

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "id_perro", insertable = false, updatable = false)
    @JsonIgnore
    private Perro perro;
}
