package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.PerroEncontrado;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

public interface PerroEncontradoCrudRepository extends CrudRepository<PerroEncontrado,Integer> {

    //Optional<List<PerroEncontrado>> findByEstadoAndEliminado(Boolean estado, Boolean eliminado);
    Optional<List<PerroEncontrado>> findByEliminado(Boolean eliminado);
    Optional<List<PerroEncontrado>> findByEstado(Boolean estado);
    Optional<PerroEncontrado> findByIdAndMail(Integer id, String mail);
    Optional<PerroEncontrado> findByCodigo(String codigo);
    //Optional<List<PerroEncontrado>> findByMailAndEstadoAndEliminado(String mail,Boolean estado,Boolean eliminado);
    Optional<List<PerroEncontrado>> findByMailAndEliminado(String mail,Boolean eliminado);
}
