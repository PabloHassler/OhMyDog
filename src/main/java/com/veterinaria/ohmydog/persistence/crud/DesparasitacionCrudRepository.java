package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Desparasitacion;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DesparasitacionCrudRepository extends CrudRepository<Desparasitacion,Integer> {
    Optional<List<Desparasitacion>> findByIdPerroAndEliminadoIsFalseOrderByFechaAsc(Integer idPerro);
    Optional<Desparasitacion> findByIdPerroAndFechaAndEliminadoIsFalse (Integer idPerro,LocalDate fecha);
}
