package com.veterinaria.ohmydog.domain.repository;


import com.veterinaria.ohmydog.domain.dto.PaseadorDTO;

import java.util.List;
import java.util.Optional;

public interface PaseadorRepositoryDTO {
    public Optional<List<PaseadorDTO>> getAllPaseadorActivoDTO();
    public Optional<List<PaseadorDTO>> getAllPaseadorInactivoDTO();
    public Optional<PaseadorDTO> listaPaseadores(String mail);
}
