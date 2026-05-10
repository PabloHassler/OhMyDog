package com.veterinaria.ohmydog.persistence.mapper;

import com.veterinaria.ohmydog.domain.dto.PaseadorDTO;
import com.veterinaria.ohmydog.persistence.entity.Paseador;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaseadorMapper {
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "mail", target = "mail"),
            @Mapping(source = "nombre", target = "nombre"),
            @Mapping(source = "ubicacion", target = "ubicacion"),
            @Mapping(source = "telefono", target = "telefono"),
            @Mapping(source="descripcion",target="descripcion")
    })
    PaseadorDTO toPaseadorDTO(Paseador paseador);

    List<PaseadorDTO> toPaseadoresDTO(List<Paseador> paseador);
    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target="estado",ignore = true),
            @Mapping(target="eliminado",ignore = true),
            @Mapping(target="codigo",ignore = true)
    })
    Paseador toPaseador(PaseadorDTO paseadorDTO);

}
