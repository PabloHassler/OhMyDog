package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.PerroService;
import com.veterinaria.ohmydog.persistence.entity.Perro;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/perros")
@AllArgsConstructor
public class PerroController {
    @Autowired
    private PerroService perroService;

    @GetMapping("/listarPerros/{idUsuario}")
    public ResponseEntity<List<Perro>> getPerros(@PathVariable("idUsuario") Integer idUsuario){
        return perroService.getPerros(idUsuario)
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/listarPerrosMail/{mail}")
    public ResponseEntity<List<Perro>> getPerrosMail (@PathVariable("mail") String mail){
        return perroService.getPerrosMail(mail)
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/savePerro/{idUsuario}")
    public ResponseEntity<?> savePerro (@PathVariable("idUsuario") Integer idUsuario , @RequestBody Perro perro){
        if(perroService.save(idUsuario,perro)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updatePerro")
    public ResponseEntity<?> updatePerro (@RequestBody Perro perro){
        if(perroService.update(perro)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deletePerro/{idPerro}")
    public ResponseEntity<?> deletePerro (@PathVariable("idPerro") Integer idPerro){
        if(perroService.delete(idPerro)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
