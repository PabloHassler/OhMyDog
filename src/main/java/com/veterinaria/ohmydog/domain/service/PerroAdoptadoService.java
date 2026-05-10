package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.PerroAdoptadoCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.PerroAdoptado;
import com.veterinaria.ohmydog.persistence.entity.PerroEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerroAdoptadoService {
    @Autowired
    public PerroAdoptadoCrudRepository perroAdoptadoCrudRepository;

    public Optional<List<PerroAdoptado>> getPerrosAdoptados (){
        return perroAdoptadoCrudRepository.findByEliminadoIsFalse();
    }
    public Optional<List<PerroAdoptado>> getPerrosAdoptados(String mail){
        return perroAdoptadoCrudRepository.findByMailAndEliminadoIsFalse(mail);
    }
    public void save(PerroAdoptado perro){
        perro.setEstado(false);
        perro.setEliminado(false);
        perroAdoptadoCrudRepository.save(perro);
    }
    public boolean delete(Integer id){
        Optional<PerroAdoptado> perroAdoptado = perroAdoptadoCrudRepository.findById(id);
        if(perroAdoptado.isPresent()){
            perroAdoptado.get().setEliminado(true);
            perroAdoptadoCrudRepository.save(perroAdoptado.get());
            return true;
        }
        return false;
    }
    public boolean deletePorAdopcion(Integer id){
        Optional<PerroAdoptado> perroAdoptado = perroAdoptadoCrudRepository.findById(id);
        if(perroAdoptado.isPresent()){
            perroAdoptado.get().setEstado(true);
            perroAdoptadoCrudRepository.save(perroAdoptado.get());
            return true;
        }
        return false;
    }

}
