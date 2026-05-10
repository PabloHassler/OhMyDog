package com.veterinaria.ohmydog.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "cuidadores")
public class Cuidador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String mail;
    private String nombre;
    private String ubicacion;
    private String telefono;

    @Column(length = 2000)
    private String descripcion;

    private String codigo;
    private Boolean estado;
    private Boolean eliminado;

}
