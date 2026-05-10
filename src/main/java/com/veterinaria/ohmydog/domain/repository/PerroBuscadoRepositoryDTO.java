package com.veterinaria.ohmydog.domain.repository;

import com.veterinaria.ohmydog.domain.dto.PerroBuscadoDTO;

import java.util.List;
import java.util.Optional;

public interface PerroBuscadoRepositoryDTO {
    public Optional<List<PerroBuscadoDTO>> getAllBuscadoActivoDTO ();
    public Optional<List<PerroBuscadoDTO>> getAllBuscadoInactivoDTO ();
    public Optional<List<PerroBuscadoDTO>> listaBuscados (String mail);

}
