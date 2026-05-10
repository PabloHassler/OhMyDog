package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.PerroBuscado;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

public interface PerroBuscadoCrudRepository extends CrudRepository<PerroBuscado,Integer> {
    //Optional<List<PerroBuscado>> findByEstadoAndEliminado(Boolean estado, Boolean eliminado);
    Optional<List<PerroBuscado>> findByEliminado(Boolean eliminado);
    Optional<List<PerroBuscado>> findByEstado(Boolean estado);
    Optional<PerroBuscado> findByIdAndMail(Integer id, String mail);
    Optional<PerroBuscado> findByCodigo(String codigo);

    //Optional<List<PerroBuscado>> findByMailAndEliminado(String mail, Boolean eliminado);
    Optional<List<PerroBuscado>> findByMailAndEliminado(String mail, Boolean eliminado);
}
