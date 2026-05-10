package com.veterinaria.ohmydog.persistence.entity;

import lombok.*;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "perros_buscados")
public class PerroBuscado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String mail;
    private String nombre;
    private String ubicacion;
    private String telefono;

    @Column(length = 2000)
    private String descripcion;

    private String foto;
    private String codigo;
    private Boolean estado;
    private Boolean eliminado;

}
