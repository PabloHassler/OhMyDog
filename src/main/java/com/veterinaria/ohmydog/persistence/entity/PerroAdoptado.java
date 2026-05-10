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
@Table(name = "perros_adoptados")
public class PerroAdoptado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String mail;
    @Column(length = 3000)
    private String descripcion;
    private Boolean estado;
    private Boolean eliminado;
}
