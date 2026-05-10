package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.PerroAdoptado;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface PerroAdoptadoCrudRepository extends CrudRepository<PerroAdoptado, Integer> {
    Optional<List<PerroAdoptado>> findByEliminadoIsFalse();
    Optional<List<PerroAdoptado>> findByMailAndEliminadoIsFalse(String mail);

}
