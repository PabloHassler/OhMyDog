package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.GeneradorDeCodigos;
import com.veterinaria.ohmydog.domain.service.MailService;
import com.veterinaria.ohmydog.domain.service.UsuarioService;
import com.veterinaria.ohmydog.persistence.entity.Usuario;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/clientes")
@AllArgsConstructor
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private MailService mailService;

    @GetMapping("/listarUsuarios")
    public ResponseEntity<List<Usuario>> getUsuarios (){
        return usuarioService.getUsuarios()
                .map(usuarios -> new ResponseEntity<>(usuarios, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/saveUsuario")
    public ResponseEntity<String> saveUsuario(@RequestBody Usuario usuario){
        String password = GeneradorDeCodigos.getRandomString();
        if(usuarioService.save(usuario, password)){
            Optional<Usuario> user= usuarioService.getUsuario(usuario.getUsername());
            String respuesta="";
            if(user.isPresent()){
                respuesta= String.valueOf(user.get().getIdUsuario());
            }
            mailService.sendMessageAltaCliente(usuario.getMail(),usuario.getUsername(),password);
            return new ResponseEntity<>(respuesta,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(usuarioService.validacion(usuario),HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updateUsuario")
    public ResponseEntity<?> updateUsuario(@RequestBody Usuario usuario){
        if(usuarioService.update(usuario)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteUsuario/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable("id") Integer id){
        Optional<Usuario> usuario = usuarioService.getUsuario(id);
        if(usuarioService.delete(id) && usuario.isPresent()){
            mailService.sendMenssageBajaCliente(usuario.get().getMail(),usuario.get().getNombre());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/updatePassword/{id}/{password}")
    public ResponseEntity<?> updatePassword(@PathVariable("id") Integer id, @PathVariable("password") String password){
        if(usuarioService.updatePassword(id,password)){
            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/getUsuario/{username}")
    public ResponseEntity<Usuario> getUsuario (@PathVariable("username") String username){
        return usuarioService.getUsuario(username)
                .map(usuario -> new ResponseEntity<>(usuario, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
