package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.dto.PerroEncontradoDTO;
import com.veterinaria.ohmydog.domain.service.FileSystemStorageService;
import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.PerroEncontradoService;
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
@RequestMapping("/encontrados")
@AllArgsConstructor
public class PerroEncontradoController {
    @Autowired
    private PerroEncontradoService perroEncontradoService;
    @Autowired
    private MailService mailService;
    @Autowired
    private FileSystemStorageService storageService;
    private final HttpServletRequest request;

    //todos los permisos
    @GetMapping("/usuarios")
    public ResponseEntity<List<PerroEncontradoDTO>> getAllEncontradoActivoDTO(){
        return perroEncontradoService.getAllEncontradoActivoDTO()
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //admin
    @GetMapping("/admin")
    public ResponseEntity<List<PerroEncontradoDTO>> getAllEncontradoInactivoDTO(){
        return perroEncontradoService.getAllEncontradoInactivoDTO()
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/listaActivos/{mail}")
    public ResponseEntity<List<PerroEncontradoDTO>> listaActivos(@PathVariable("mail") String mail){
        return perroEncontradoService.listaBuscados(mail)
                .map(perros -> new ResponseEntity<>(perros, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //admin
    @PostMapping("/adminSave/{id}")
    public ResponseEntity<?> saveAdmin(@PathVariable("id") Integer id){
        if(perroEncontradoService.saveAdmin(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //todos los permisos
    @PostMapping("/usuarioSave")
    public ResponseEntity<PerroEncontradoDTO> saveUsuario(@ModelAttribute PerroEncontradoDTO perroEncontradoSave, @RequestParam("file") MultipartFile multipartFile){
        String path = storageService.store(multipartFile);
        String host = request.getRequestURL().toString().replace(request.getRequestURI(),"");
        String url = ServletUriComponentsBuilder
                .fromHttpUrl(host)
                .path("/ohmydog/api/media/")
                .path(path)
                .toUriString();
        perroEncontradoSave.setFoto(url);
        return new ResponseEntity<>(perroEncontradoService.save(perroEncontradoSave,false),HttpStatus.CREATED);
    }
    //usuarios registrados
    @DeleteMapping("/delete/{id}/{mail}")
    public ResponseEntity<?> delete (@PathVariable("id") Integer id, @PathVariable String mail){
        if(perroEncontradoService.delete(id,mail)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/adminUpdate")
    public void update (@RequestBody PerroEncontradoDTO perroEncontradoUpdate){
        perroEncontradoService.update(perroEncontradoUpdate);
    }

    //todos los permisos
    @PostMapping("/authDelete/{id}/{mail}")
    public ResponseEntity<?> authDelete(@PathVariable("id") Integer id, @PathVariable("mail") String mail){
        if(perroEncontradoService.isPerroEncontrado(id,mail).isPresent()){
            mailService.sendMessageUsuarioBaja(mail,perroEncontradoService.isPerroEncontrado(id,mail).get().getCodigo());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //todos los permisos
    @DeleteMapping("/DeleteNoRegistrado/{auth}/{mail}")
    public ResponseEntity<?> bajaNoRegistrado(@PathVariable("auth") String codigo,@PathVariable("mail") String mail){
        if(perroEncontradoService.deleteForCodigo(codigo,mail)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/contacto/{mailUsuario}/{nombre}/{mailReceptor}")
    public ResponseEntity<?> contacto (@PathVariable("mailUsuario") String mail, @PathVariable("nombre") String nombre, @PathVariable("mailReceptor") String mailCuidador){

        mailService.sendMessageContacto(mail,nombre,mailCuidador,"Perro Encontrado");
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
