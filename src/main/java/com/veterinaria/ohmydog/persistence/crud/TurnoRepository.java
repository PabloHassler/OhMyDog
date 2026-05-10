package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Turno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public class TurnoRepository {
    @Autowired
    private TurnoCrudRepository turnoCrudRepository;

    public Optional<List<Turno>> getTurnosPendientesAdmin (){
        return turnoCrudRepository.findByEstadoAndEliminado(false,false);
    }
    public Optional<List<Turno>> getTurnosAceptadosAdmin (){
        return turnoCrudRepository.findByEstadoAndEliminado(true,false);
    }
    public Optional<List<Turno>> getTurnosUsuarios(String mail){
        return turnoCrudRepository.findByUsernameAndEliminado(mail,false);
    }
    public Optional<Turno> getTurno (Integer id){
        return turnoCrudRepository.findById(id);
    }
    public Turno save (Turno turno){
        return turnoCrudRepository.save(turno);
    }
    public Boolean delete (Integer id){
        Optional<Turno> turno = turnoCrudRepository.findById(id);
        if (turno.isPresent()){
            turno.get().setEliminado(true);
            turno.get().setMotivo("Turno Cancelado");
            turnoCrudRepository.save(turno.get());
            return true;
        }
        return false;
    }
    public Boolean update (Integer id,LocalDate fecha, LocalTime hora){
        Optional<Turno> turno = turnoCrudRepository.findById(id);
        if (turno.isPresent()){
            turno.get().setFecha(fecha);
            turno.get().setHorario(hora);
            turno.get().setModificado(true);
            turnoCrudRepository.save(turno.get());
            return true;
        }
        return false;
    }
    public Optional<Turno> hayTurno(LocalDate fecha, LocalTime hora){
        return turnoCrudRepository.findByFechaAndHorarioAndEliminadoIsFalse(fecha,hora);
    }
    public Optional<Turno> hayTurno(String perro,LocalDate fecha){
        return turnoCrudRepository.findByPerroAndFechaAndEliminadoIsFalse(perro,fecha);
    }
    public Optional<Turno> hayTurnoMismoMotivo(String perro,String motivo){
        return turnoCrudRepository.findByPerroAndMotivoAndEliminadoIsFalse(perro,motivo);
    }
    public Optional<Turno> getTurnoId(Integer id){
        return turnoCrudRepository.findById(id);
    }
}
