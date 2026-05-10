package com.veterinaria.ohmydog.persistence.entity;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UsuarioPerro implements Serializable {
    private Integer idUsuario;
    private Integer idPerro;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsuarioPerro)) return false;
        UsuarioPerro that = (UsuarioPerro) o;
        return Objects.equals(idUsuario, that.idUsuario) && Objects.equals(idPerro, that.idPerro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idPerro);
    }
}
