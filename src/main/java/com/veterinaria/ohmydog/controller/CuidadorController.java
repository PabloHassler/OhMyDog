package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.dto.CuidadorDTO;
import com.veterinaria.ohmydog.domain.service.CuidadorService;
import com.veterinaria.ohmydog.domain.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuidadores")
public class CuidadorController {
    @Autowired
    private CuidadorService cuidadorService;
    @Autowired
    private MailService mailService;

    @GetMapping("/usuarios")
    public ResponseEntity<List<CuidadorDTO>> getAllCuidadorActivoDTO(){
        return cuidadorService.getAllCuidadorActivoDTO()
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/listaActivos/{mail}")
    public ResponseEntity<CuidadorDTO> listaCuidadores(@PathVariable("mail") String mail){
        return cuidadorService.listaCuidadores(mail)
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/admin")
    public ResponseEntity<List<CuidadorDTO>> getAllCuidadorInactivoDTO(){
        return cuidadorService.getAllCuidadorInactivoDTO()
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/usuarioSave")
    public ResponseEntity<?> saveUsuario (@RequestBody CuidadorDTO cuidadorSave){
        CuidadorDTO cuidadorDTO = cuidadorService.save(cuidadorSave);
        if(cuidadorDTO.getId()!=null){
            return new ResponseEntity<>(cuidadorDTO,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/adminSave/{id}")
    public ResponseEntity<?> saveAdmin(@PathVariable ("id") Integer idUsuario){
        if(cuidadorService.saveAdmin(idUsuario)) {
            mailService.sendMessageAlta(cuidadorService.obtenerMail(idUsuario), "cuidador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/adminDelete/{id}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id){
        if(cuidadorService.delete(id)) {
            mailService.sendMenssageDenegado(cuidadorService.obtenerMail(id), "cuidador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/adminUpdate")
    public void update (@RequestBody CuidadorDTO cuidadorUpdate){
        cuidadorService.update(cuidadorUpdate);
    }
    @PostMapping("/authDelete/{id}/{mail}")
    public ResponseEntity<?> authDelete(@PathVariable("id") Integer id, @PathVariable("mail") String mail){
        if(cuidadorService.isCuidadorBuscado(id,mail).isPresent()){
            mailService.sendMessageCodigo(mail,cuidadorService.isCuidadorBuscado(id,mail).get().getCodigo());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteNoRegistrado/{auth}/{mail}")
    public ResponseEntity<?> bajaNoRegistrado(@PathVariable("auth") String codigo,@PathVariable("mail") String mail){
        if(cuidadorService.deleteByCodigo(codigo,mail)) {
            mailService.sendMessageBaja(mail,"cuidador");
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/contacto/{mailUsuario}/{nombre}/{mailReceptor}")
    public ResponseEntity<?> contacto (@PathVariable("mailUsuario") String mail, @PathVariable("nombre") String nombre, @PathVariable("mailReceptor") String mailCuidador){
        
        mailService.sendMessageContacto(mail,nombre,mailCuidador,"cuidador");
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
