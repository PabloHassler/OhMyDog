package com.veterinaria.ohmydog.domain.repository;

import com.veterinaria.ohmydog.domain.dto.CuidadorDTO;

import java.util.List;
import java.util.Optional;

public interface CuidadorRepositoryDTO {
    public Optional<List<CuidadorDTO>> getAllCuidadorActivoDTO();
    public Optional<List<CuidadorDTO>> getAllCuidadorInactivoDTO();
    public Optional<CuidadorDTO> listaCuidadores(String mail);

}
