package com.veterinaria.ohmydog.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PerroEncontradoDTO {
    private Integer id;
    private String mail;
    private String ubicacion;
    private String telefono;
    private String descripcion;
    private String foto;
    private String eliminado;
}
