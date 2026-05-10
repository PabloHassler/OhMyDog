package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.RevisionMedica;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RevisionMedicaCrudRepository extends CrudRepository<RevisionMedica,Integer> {
    Optional<List<RevisionMedica>> findByIdPerroAndEliminadoIsFalseOrderByFechaAsc (Integer idPerro);
    Optional<RevisionMedica> findByIdPerroAndFechaAndEliminadoIsFalse (Integer idPerro,LocalDate fecha);
}
