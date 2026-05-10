package com.veterinaria.ohmydog.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CuidadorDTO {
    private Integer id;
    private String mail;
    private String nombre;
    private String ubicacion;
    private String telefono;
    private String descripcion;
}
