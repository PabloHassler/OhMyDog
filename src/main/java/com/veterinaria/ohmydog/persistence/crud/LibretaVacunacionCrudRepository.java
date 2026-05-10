package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.LibretaVacunacion;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LibretaVacunacionCrudRepository extends CrudRepository<LibretaVacunacion,Integer> {
    Optional<List<LibretaVacunacion>> findByIdPerroAndEliminadoIsFalseOrderByFechaAsc(Integer idPerro);
    Optional<LibretaVacunacion> findByIdPerroAndFechaAndEliminadoIsFalse(Integer idPerro, LocalDate fecha);
}
