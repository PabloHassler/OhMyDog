package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.PerroCrudRepository;
import com.veterinaria.ohmydog.persistence.crud.UsuarioCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.Perro;
import com.veterinaria.ohmydog.persistence.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerroService {
    @Autowired
    private PerroCrudRepository perroCrudRepository;
    @Autowired
    private UsuarioCrudRepository usuarioCrudRepository;

    public Optional<List<Perro>> getPerros(Integer idUsuario){
        return perroCrudRepository.findByIdUsuarioAndEstadoTrue(idUsuario);
    }
    public Optional<List<Perro>> getPerrosMail(String mail){
        Optional<Usuario> usuario = usuarioCrudRepository.findByUsernameAndLockedFalse(mail);
        return usuario.map(value -> perroCrudRepository.findByIdUsuarioAndEstadoTrue(value.getIdUsuario())).orElse(null);
    }
    public boolean save (Integer idUsuario,Perro perro){
        Optional<Usuario> usuario = usuarioCrudRepository.findById(idUsuario);
        if(perroCrudRepository.findByIdUsuarioAndNombreAndEstadoTrue(idUsuario,perro.getNombre()).isEmpty() && usuario.isPresent()){
            perro.setEstado(true);
            perro.setIdUsuario(idUsuario);
            perro.setUsuario(usuario.get());
            perroCrudRepository.save(perro);
            return true;
        }
        return false;
    }
    public boolean update (Perro perro){
        if(perroCrudRepository.existsById(perro.getIdPerro())){
            perroCrudRepository.save(perro);
            return true;
        }
        return false;
    }
    public boolean delete (Integer idPerro){
        Optional<Perro> perro = perroCrudRepository.findById(idPerro);
        if(perro.isPresent()){
            perro.get().setEstado(false);
            perroCrudRepository.save(perro.get());
            return true;
        }
        return false;
    }
}
