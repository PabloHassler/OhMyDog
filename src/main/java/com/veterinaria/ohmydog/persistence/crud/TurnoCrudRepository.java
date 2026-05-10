package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Turno;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface TurnoCrudRepository extends CrudRepository<Turno, Integer> {
    public Optional<Turno> findByFechaAndHorarioAndEliminadoIsFalse (LocalDate fecha, LocalTime horario);
    public Optional<Turno> findByPerroAndFechaAndEliminadoIsFalse (String perro,LocalDate fecha);
    public Optional<Turno> findByPerroAndMotivoAndEliminadoIsFalse (String perro, String motivo);
    public Optional<List<Turno>> findByEstadoAndEliminado (Boolean estado,Boolean eliminado);
    public Optional<List<Turno>> findByEstado (Boolean estado);
    public Optional<List<Turno>> findByEliminado(Boolean eliminado);
    public Optional<List<Turno>> findByEstadoAndModificado (Boolean estado, Boolean modificado);
    public Optional<List<Turno>> findByEstadoAndModificadoAndEliminado (Boolean estado, Boolean modificado, Boolean eliminado);
    public Optional<List<Turno>> findByUsernameAndEliminado(String username, Boolean eliminado);
}
