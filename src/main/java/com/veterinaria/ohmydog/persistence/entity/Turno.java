package com.veterinaria.ohmydog.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "turnos")
public class Turno {
    //datos del cliente enviados
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;
    private String perro;
    private String tipo;
    private String motivo;
    private String franja;
    private Boolean estado;
    private Boolean modificado;
    private Boolean eliminado;
    //datos del veterinario respondidos
    private LocalDate fecha;
    private LocalTime horario;

}
