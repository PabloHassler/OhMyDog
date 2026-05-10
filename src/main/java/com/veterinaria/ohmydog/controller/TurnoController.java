package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.TurnoService;
import com.veterinaria.ohmydog.persistence.entity.Turno;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/turnos")
@AllArgsConstructor
public class TurnoController {
    @Autowired
    private TurnoService turnoService;
    @Autowired
    private MailService mailService;

    @GetMapping("/adminPendientes")
    public ResponseEntity<List<Turno>> getTurnosPendientesAdmin (){
        return turnoService.getTurnosPendientesAdmin()
                .map(turnos -> new ResponseEntity<>(turnos, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/adminAceptados")
    public ResponseEntity<List<Turno>> getTurnosAceptadosAdmin(){
        return turnoService.getTurnosAceptadosAdmin()
                .map(turnos -> new ResponseEntity<>(turnos, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/usuarios/{mail}")
    public ResponseEntity<List<Turno>> getTurnosUsuarios(@PathVariable("mail") String mail){
        return turnoService.getTurnosUsuarios(mail)
                .map(turnos -> new ResponseEntity<>(turnos, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/adminSave/{id}/{fecha}/{hora}")
    public ResponseEntity<?> saveAdmin (@PathVariable("id") Integer id, @PathVariable("fecha")String fecha, @PathVariable("hora")String hora){
        Optional<Turno> turno = turnoService.getTurnoId(id);
        if(turnoService.saveAdmin(id,fecha,hora) && turno.isPresent()){
            mailService.sendMessageNuevoTurno(turno.get().getUsername(),turno.get().getFecha(),turno.get().getHorario());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/adminDelete/{id}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id){
        Optional<Turno> turno = turnoService.getTurnoId(id);
        if(turnoService.deleteTurno(id) && turno.isPresent()){
            mailService.sendMessageBajaTurno(turno.get().getUsername(),turno.get().getFecha(), turno.get().getHorario());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/saveUsuario")
    public ResponseEntity<String> saveUsuario (@RequestBody Turno turnoNuevo){
        if(turnoService.saveUsuario(turnoNuevo))
            return new ResponseEntity<>(HttpStatus.CREATED);
        return new ResponseEntity<>(turnoService.validacion(turnoNuevo),HttpStatus.NOT_FOUND);
    }
    @PostMapping("/usuarioUpdate/{id}")
    public ResponseEntity<?> updateUsuario (@PathVariable("id") Integer id){
        if(turnoService.updateUsuario(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
