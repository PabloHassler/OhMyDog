package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Perro;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface PerroCrudRepository extends CrudRepository<Perro,Integer> {
    Optional<Perro> findByNombreAndEstadoTrue (String nombre);
    Optional<List<Perro>> findByIdUsuarioAndEstadoTrue (Integer idUsuario);
    Optional<Perro> findByIdUsuarioAndNombreAndEstadoTrue (Integer idUsuario, String nombre);

}
