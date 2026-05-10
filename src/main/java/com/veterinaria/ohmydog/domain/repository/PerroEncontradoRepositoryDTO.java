package com.veterinaria.ohmydog.domain.repository;


import com.veterinaria.ohmydog.domain.dto.PerroEncontradoDTO;

import java.util.List;
import java.util.Optional;

public interface PerroEncontradoRepositoryDTO {
    public Optional<List<PerroEncontradoDTO>> getAllEncontradoActivoDTO ();
    public Optional<List<PerroEncontradoDTO>> getAllEncontradoInactivoDTO ();
    public Optional<List<PerroEncontradoDTO>> listaBuscados(String mail);
}
