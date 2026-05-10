package com.veterinaria.ohmydog.persistence.mapper;

import com.veterinaria.ohmydog.domain.dto.PerroEncontradoDTO;
import com.veterinaria.ohmydog.persistence.entity.PerroEncontrado;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PerroEncontradoMapper {
    @Mappings({
            @Mapping(source="id",target="id"),
            @Mapping(source="mail",target="mail"),
            @Mapping(source="ubicacion",target="ubicacion"),
            @Mapping(source="telefono",target="telefono"),
            @Mapping(source="descripcion",target="descripcion"),
            @Mapping(source="foto",target="foto"),
            @Mapping(source="eliminado",target="eliminado")

    })
    PerroEncontradoDTO toPerroEncontradoDTO(PerroEncontrado perroEncontrado);

    List<PerroEncontradoDTO> toPerrosEncontradosDTO(List<PerroEncontrado> perroEncontrado);
    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target="codigo",ignore = true),
            @Mapping(target="estado",ignore = true),
            @Mapping(target="eliminado",ignore = true)

    })
    PerroEncontrado toPerroEncontrado(PerroEncontradoDTO perroEncontradoDTO);
}
