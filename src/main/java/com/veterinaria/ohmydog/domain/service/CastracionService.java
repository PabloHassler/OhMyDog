package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.CastracionCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.Castracion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CastracionService {
    @Autowired
    private CastracionCrudRepository castracionCrudRepository;

    public Optional<Castracion> getCastracion (Integer idPerro){
        return castracionCrudRepository.findByIdPerroOrderByFechaAsc(idPerro);
    }
    public boolean save (Castracion castracion){
        Optional<Castracion> yaFueCastrado= castracionCrudRepository.findByIdPerroOrderByFechaAsc(castracion.getIdPerro());
        if(yaFueCastrado.isEmpty()){
            castracionCrudRepository.save(castracion);
            return true;
        }
        return false;
    }
    public boolean update (Castracion castracion){
        Optional<Castracion> castrado= castracionCrudRepository.findById(castracion.getIdCastracion());
        if(castrado.isPresent()){
            castracionCrudRepository.save(castracion);
            return true;
        }
        return false;
    }

}
