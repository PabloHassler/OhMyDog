package com.veterinaria.ohmydog.persistence.entity;

import lombok.*;

import javax.persistence.criteria.CriteriaBuilder;
import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class PerroHistorial implements Serializable {
    private Integer idPerro;
    private Integer idHistorial;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PerroHistorial)) return false;
        PerroHistorial that = (PerroHistorial) o;
        return Objects.equals(idPerro, that.idPerro) && Objects.equals(idHistorial, that.idHistorial);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPerro, idHistorial);
    }
}
