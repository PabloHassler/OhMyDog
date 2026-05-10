package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.dto.PaseadorDTO;
import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.PaseadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paseadores")
public class PaseadorController {
    @Autowired
    private PaseadorService paseadorService;
    @Autowired
    private MailService mailService;

    @GetMapping("/usuarios")
    public ResponseEntity<List<PaseadorDTO>> getAllPaseadorActivoDTO(){
        return paseadorService.getAllPaseadorActivoDTO()
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/listaActivos/{mail}")
    public ResponseEntity<PaseadorDTO> listaPaseadores(@PathVariable("mail") String mail){
        return paseadorService.listaPaseadores(mail)
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/admin")
    public ResponseEntity<List<PaseadorDTO>> getAllPaseadorInactivoDTO(){
        return paseadorService.getAllPaseadorInactivoDTO()
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/usuarioSave")
    public ResponseEntity<?> saveUsuario (@RequestBody PaseadorDTO paseadorSave){
        PaseadorDTO paseadorDTO = paseadorService.save(paseadorSave);
        if(paseadorDTO.getId()!=null){
            return new ResponseEntity<>(paseadorDTO,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/adminSave/{id}")
    public ResponseEntity<?> saveAdmin(@PathVariable ("id") Integer idUsuario){
        if(paseadorService.saveAdmin(idUsuario)) {
            mailService.sendMessageAlta(paseadorService.obtenerMail(idUsuario),"paseador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/adminDelete/{id}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id){
        if(paseadorService.delete(id)) {
            mailService.sendMenssageDenegado(paseadorService.obtenerMail(id),"paseador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/adminUpdate")
    public void update (@RequestBody PaseadorDTO paseadorUpdate){
        paseadorService.update(paseadorUpdate);
    }
    @PostMapping("/authDelete/{id}/{mail}")
    public ResponseEntity<?> authDelete(@PathVariable("id") Integer id, @PathVariable("mail") String mail){
        if(paseadorService.isPaseadorBuscado(id,mail).isPresent()){
            mailService.sendMessageCodigo(mail,paseadorService.isPaseadorBuscado(id,mail).get().getCodigo());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteNoRegistrado/{auth}/{mail}")
    public ResponseEntity<?> bajaNoRegistrado(@PathVariable("auth") String codigo,@PathVariable("mail") String mail){
        if(paseadorService.deleteByCodigo(codigo,mail)) {
            mailService.sendMessageBaja(mail, "paseador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/contacto/{mailUsuario}/{nombre}/{mailReceptor}")
    public ResponseEntity<?> contacto (@PathVariable("mailUsuario") String mail, @PathVariable("nombre") String nombre, @PathVariable("mailReceptor") String mailCuidador){
        mailService.sendMessageContacto(mail,nombre,mailCuidador,"paseador");
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
