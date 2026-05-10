package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.TurnoRepository;
import com.veterinaria.ohmydog.persistence.entity.Turno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class TurnoService {
    @Autowired
    private TurnoRepository turnoRepository;

    public Optional<List<Turno>> getTurnosPendientesAdmin (){
        return turnoRepository.getTurnosPendientesAdmin();
    }
    public Optional<List<Turno>> getTurnosAceptadosAdmin (){
        return turnoRepository.getTurnosAceptadosAdmin();
    }
    public Optional<List<Turno>> getTurnosUsuarios(String mail){
        return turnoRepository.getTurnosUsuarios(mail);
    }
    public boolean saveUsuario (Turno turno){
        LocalDate fechaActual = LocalDate.now();
        Optional<Turno> turnoExiste = turnoRepository.hayTurno(turno.getPerro(),turno.getFecha());
        Optional<Turno> turnoMismoMotivo = turnoRepository.hayTurnoMismoMotivo(turno.getPerro(),turno.getMotivo());
        if(fechaActual.compareTo(turno.getFecha()) < 0 && turnoExiste.isEmpty() && turnoMismoMotivo.isEmpty()) {
            turno.setModificado(false);
            turno.setEstado(false);
            turno.setEliminado(false);
            turnoRepository.save(turno);
            return true;
        }
        return false;
    }
    public String validacion(Turno turno){
        String respuesta="";
        Optional<Turno> turnoExiste = turnoRepository.hayTurno(turno.getPerro(),turno.getFecha());
        Optional<Turno> turnoMismoMotivo = turnoRepository.hayTurnoMismoMotivo(turno.getPerro(),turno.getMotivo());
        LocalDate fechaActual = LocalDate.now();
        if(fechaActual.compareTo(turno.getFecha()) < 0){
            respuesta="-La fecha seleccionada es anterior a la actual\n";
        }
        if(turnoExiste.isPresent()){
            respuesta = respuesta +"-Ya hay un turno para tu mascota en esa fecha\n";
        }
        if(turnoMismoMotivo.isPresent()){
            respuesta = respuesta + "-Ya hay un turno para tu mascota activo por el mismo motivo seleccionado\n";
        }
        return respuesta;
    }
    public Boolean updateUsuario (Integer id){
        Optional<Turno> turno = turnoRepository.getTurno(id);
        if(turno.isPresent()) {
            turno.get().setModificado(true);
            turno.get().setMotivo("Cambiar Turno");
            turnoRepository.save(turno.get());
            return true;
        }
        return false;
    }
    public Boolean saveAdmin (Integer id, String fecha, String horario){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(fecha, formatter);
        if (turnoRepository.hayTurno(localDate,LocalTime.parse(horario)).isEmpty()) {
            Optional<Turno> turno = turnoRepository.getTurno(id);
            if (turno.isPresent()) {
                turno.get().setModificado(false);
                turno.get().setEstado(true);
                turno.get().setFecha(localDate);
                turno.get().setHorario(LocalTime.parse(horario));
                turnoRepository.save(turno.get());
                return true;
            }
        }
        return false;
    }
    public Boolean deleteTurno(Integer id){
        return turnoRepository.delete(id);
    }
    public Optional<Turno> getTurnoId(Integer id){
        return turnoRepository.getTurnoId(id);
    }
}
