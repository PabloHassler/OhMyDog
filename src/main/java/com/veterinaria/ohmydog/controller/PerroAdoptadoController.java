package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.PerroAdoptadoService;
import com.veterinaria.ohmydog.persistence.entity.PerroAdoptado;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/adopcion")
@AllArgsConstructor
public class PerroAdoptadoController {
    @Autowired
    public PerroAdoptadoService perroAdoptadoService;
    @Autowired
    public MailService mailService;

    @GetMapping("/perrosEnAdopcion")
    public ResponseEntity<List<PerroAdoptado>> getPerrosEnAdopcion(){
        return perroAdoptadoService.getPerrosAdoptados()
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/perrosEnAdopcionPorMail/{mail}")
    public ResponseEntity<List<PerroAdoptado>> getPerrosEnAdopcionPorMail(@PathVariable("mail") String mail){
        return perroAdoptadoService.getPerrosAdoptados(mail)
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody PerroAdoptado perroAdoptado){
        perroAdoptadoService.save(perroAdoptado);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    @DeleteMapping("/deleteAdopcion/{id}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id){
        if(perroAdoptadoService.delete(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deletePorAdopcion/{id}")
    public ResponseEntity<?> deletePorAdopcion (@PathVariable("id") Integer id){
        if(perroAdoptadoService.deletePorAdopcion(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/contacto/{mailUsuario}/{nombre}/{mailReceptor}")
    public ResponseEntity<?> contacto (@PathVariable("mailUsuario") String mail, @PathVariable("nombre") String nombre, @PathVariable("mailReceptor") String mailCuidador){

        mailService.sendMessageContacto(mail,nombre,mailCuidador,"Perro Adoptado");
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
