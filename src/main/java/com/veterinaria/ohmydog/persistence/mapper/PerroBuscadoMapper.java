package com.veterinaria.ohmydog.persistence.mapper;

import com.veterinaria.ohmydog.domain.dto.PerroBuscadoDTO;
import com.veterinaria.ohmydog.persistence.entity.PerroBuscado;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PerroBuscadoMapper {
    @Mappings({
            @Mapping(source="id",target="id"),
            @Mapping(source="mail",target="mail"),
            @Mapping(source="nombre",target="nombre"),
            @Mapping(source="ubicacion",target="ubicacion"),
            @Mapping(source="telefono",target="telefono"),
            @Mapping(source="descripcion",target="descripcion"),
            @Mapping(source="foto",target="foto"),
            @Mapping(source="eliminado",target="eliminado")

    })
    PerroBuscadoDTO toPerroBuscadoDTO(PerroBuscado perroBuscado);

    List<PerroBuscadoDTO> toPerrosBuscadosDTO(List<PerroBuscado> perroBuscado);
    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target="codigo",ignore = true),
            @Mapping(target="estado",ignore = true),
            @Mapping(target="eliminado",ignore = true)

    })
    PerroBuscado toPerroBuscado(PerroBuscadoDTO perroBuscadoDTO);
}
