package com.veterinaria.ohmydog.persistence.crud;



import com.veterinaria.ohmydog.persistence.entity.Paseador;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;


public interface PaseadorCrudRepository extends CrudRepository<Paseador,Integer> {
    Optional<List<Paseador>> findByEstadoAndEliminado(Boolean estado, Boolean eliminado);
    Optional<Paseador> findByIdAndMailAndEstado(Integer id, String mail, Boolean estado);
    //Optional<Cuidador> findByMailAndEstado(String mail,Boolean estado);
    Optional<Paseador> findByMailAndEliminado(String mail, Boolean eliminado);
    Optional<Paseador> findByCodigo(String codigo);
}
