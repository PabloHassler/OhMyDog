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
@Table(name = "revisiones_medicas")
public class RevisionMedica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_revision", nullable = false)
    private Integer idRevision;

    @Column(name="id_perro", nullable = false)
    private Integer idPerro;

    @Column(length = 4000)
    private String observacion;

    private LocalDate fecha;
    private boolean eliminado;

    @ManyToOne
    @JoinColumn(name = "id_perro", insertable = false, updatable = false)
    @JsonIgnore
    private Perro perro;
}
