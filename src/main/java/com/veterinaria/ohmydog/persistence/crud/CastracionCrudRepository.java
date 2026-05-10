package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Castracion;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CastracionCrudRepository extends CrudRepository<Castracion,Integer> {
    Optional<Castracion> findByIdPerroOrderByFechaAsc(Integer idPerro);

}
