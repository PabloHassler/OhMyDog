package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.UsuarioCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioCrudRepository usuarioCrudRepository;

    public Optional<List<Usuario>> getUsuarios (){
        return usuarioCrudRepository.findByRoleAndLockedFalse("CUSTOMER");
    }
    public boolean save (Usuario usuario,String password){
        Optional<Usuario> usuarioDNI = usuarioCrudRepository.findByDniAndLockedFalse(usuario.getDni());
        if(usuarioCrudRepository.findByUsernameAndLockedFalse(usuario.getMail()).isEmpty() && usuarioDNI.isEmpty()){
            usuario.setLocked(false);
            usuario.setUsername(usuario.getMail());
            usuario.setPassword(EncryptService.encryptPassword(password));
            usuario.setRole("CUSTOMER");
            usuarioCrudRepository.save(usuario);
            return true;
        }
        return false;
    }
    public String validacion(Usuario usuario){
        String respuesta ="";
        Optional<Usuario> usuarioDNI = usuarioCrudRepository.findByDniAndLockedFalse(usuario.getDni());
        Optional<Usuario> usuarioMail = usuarioCrudRepository.findByUsernameAndLockedFalse(usuario.getMail());
        if (usuarioDNI.isPresent()){
            respuesta = "-El DNI del usuario ya fue registrado\n";
        }
        if (usuarioMail.isPresent()){
            respuesta = respuesta + "-El Mail del usuario ya se encuentra registrado\n";
        }
        return respuesta;
    }
    public boolean update (Usuario usuario){
        Optional<Usuario> user = usuarioCrudRepository.findByUsernameAndLockedFalse(usuario.getUsername());
        if(user.isPresent()){
            usuarioCrudRepository.save(usuario);
            return true;
        }
        return false;
    }
    public boolean delete (Integer id){
        Optional<Usuario> usuario = usuarioCrudRepository.findById(id);
        if(usuario.isPresent()){

            usuario.get().setUsername("eliminado");
            usuario.get().setLocked(true);
            usuarioCrudRepository.save(usuario.get());
            return true;
        }
        return false;
    }
    public boolean updatePassword(Integer idUsuario, String pass){
        Optional<Usuario> usuario = usuarioCrudRepository.findById(idUsuario);
        if(usuario.isPresent()){
            usuario.get().setPassword(EncryptService.encryptPassword(pass));
            usuarioCrudRepository.save(usuario.get());
            return true;
        }
        return false;
    }
    public Optional<Usuario> getUsuario (String username){
        return usuarioCrudRepository.findByUsername(username);
    }
    public Optional<Usuario> getUsuario (Integer id){
        return usuarioCrudRepository.findById(id);
    }
}
