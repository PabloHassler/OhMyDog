package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.DesparasitacionCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.Desparasitacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DesparasitacionService {

    @Autowired
    private DesparasitacionCrudRepository desparasitacionCrudRepository;

    public Optional<List<Desparasitacion>> getDesparacitados(Integer idPerro){
        return desparasitacionCrudRepository.findByIdPerroAndEliminadoIsFalseOrderByFechaAsc(idPerro);
    }
    public boolean save (Desparasitacion desparasitacion){
        Optional<Desparasitacion> desp = desparasitacionCrudRepository.findByIdPerroAndFechaAndEliminadoIsFalse(desparasitacion.getIdPerro(),desparasitacion.getFecha());
        if(desp.isEmpty()){
            desparasitacion.setEliminado(false);
            desparasitacionCrudRepository.save(desparasitacion);
            return true;
        }
        return false;
    }
    public boolean update (Desparasitacion desparasitacion){
        Optional<Desparasitacion> desp = desparasitacionCrudRepository.findById(desparasitacion.getIdDesparasitacion());
        if(desp.isPresent()){
            desparasitacionCrudRepository.save(desparasitacion);
            return true;
        }
        return false;
    }
    public boolean delete (Integer idDesparasitacion){
        Optional<Desparasitacion> desp = desparasitacionCrudRepository.findById(idDesparasitacion);
        if(desp.isPresent()){
            desp.get().setEliminado(true);
            desparasitacionCrudRepository.save(desp.get());
            return true;
        }
        return false;
    }
}
