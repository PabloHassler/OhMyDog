package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.dto.CuidadorDTO;
import com.veterinaria.ohmydog.domain.dto.PerroBuscadoDTO;
import com.veterinaria.ohmydog.domain.service.FileSystemStorageService;
import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.PerroBuscadoService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/perdidos")
@AllArgsConstructor
public class PerroBuscadoController {
    @Autowired
    private PerroBuscadoService perroBuscadoService;
    @Autowired
    private MailService mailService;
    @Autowired
    private FileSystemStorageService storageService;
    private final HttpServletRequest request;

    //todos los permisos
    @GetMapping("/usuarios")
    public ResponseEntity<List<PerroBuscadoDTO>> getAllBuscadoActivoDTO(){
        return perroBuscadoService.getAllBuscadoActivoDTO()
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //admin
    @GetMapping("/admin")
    public ResponseEntity<List<PerroBuscadoDTO>> getAllBuscadoInactivoDTO(){
        return perroBuscadoService.getAllBuscadoInactivoDTO()
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/listaActivos/{mail}")
    public ResponseEntity<List<PerroBuscadoDTO>> listaPerrosBuscados(@PathVariable("mail") String mail){
        return perroBuscadoService.listaBuscados(mail)
                .map(cuid -> new ResponseEntity<>(cuid, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //admin
    @PostMapping("/adminSave/{id}")
    public ResponseEntity<?> saveAdmin(@PathVariable("id") Integer id){
        if(perroBuscadoService.saveAdmin(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //todos los permisos
    @PostMapping("/usuarioSave")
    public ResponseEntity<PerroBuscadoDTO> saveUsuario(@RequestParam("file")MultipartFile multipartFile, @ModelAttribute PerroBuscadoDTO perroBuscadoSave){
        String path = storageService.store(multipartFile);
        String host = request.getRequestURL().toString().replace(request.getRequestURI(),"");
        String url = ServletUriComponentsBuilder
                .fromHttpUrl(host)
                .path("/ohmydog/api/media/")
                .path(path)
                .toUriString();
        perroBuscadoSave.setFoto(url);
        return new ResponseEntity<>(perroBuscadoService.save(perroBuscadoSave,false),HttpStatus.CREATED);
    }
    //usuarios registrados
    @DeleteMapping("/delete/{id}/{mail}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id, @PathVariable String mail){
        if(perroBuscadoService.delete(id,mail)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/adminUpdate")
    public void update (@RequestBody PerroBuscadoDTO perroBuscadoUpdate){
        perroBuscadoService.update(perroBuscadoUpdate);
    }

    //todos los permisos
    @PostMapping("/authDelete/{id}/{mail}")
    public ResponseEntity<?> authDelete(@PathVariable("id") Integer id, @PathVariable("mail") String mail){
        if(perroBuscadoService.isPerroBuscado(id,mail).isPresent()){
            mailService.sendMessageUsuarioBaja(mail,perroBuscadoService.isPerroBuscado(id,mail).get().getCodigo());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //todos los permisos
    @DeleteMapping("/deleteNoRegistrado/{auth}/{mail}")
    public ResponseEntity<?> bajaNoRegistrado(@PathVariable("auth") String codigo,@PathVariable("mail") String mail){
        if(perroBuscadoService.deleteForCodigo(codigo,mail)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/contacto/{mailUsuario}/{nombre}/{mailReceptor}")
    public ResponseEntity<?> contacto (@PathVariable("mailUsuario") String mail, @PathVariable("nombre") String nombre, @PathVariable("mailReceptor") String mailCuidador){

        mailService.sendMessageContacto(mail,nombre,mailCuidador,"Perro Perdido");
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
