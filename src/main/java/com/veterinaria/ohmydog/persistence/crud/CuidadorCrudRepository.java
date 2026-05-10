package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Cuidador;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

public interface CuidadorCrudRepository extends CrudRepository<Cuidador,Integer> {
    Optional<List<Cuidador>> findByEstadoAndEliminado(Boolean estado, Boolean eliminado);
    Optional<Cuidador> findByIdAndMailAndEstado(Integer id, String mail, Boolean estado);
    //Optional<Cuidador> findByMailAndEstado(String mail,Boolean estado);
    Optional<Cuidador> findByMailAndEliminado(String mail,Boolean eliminado);
    Optional<Cuidador> findByCodigo(String codigo);

}
