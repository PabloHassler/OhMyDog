package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.LibretaVacunacionCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.LibretaVacunacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibretaVacunacionService {
    @Autowired
    private LibretaVacunacionCrudRepository libretaVacunacionCrudRepository;

    public Optional<List<LibretaVacunacion>> getVacunaciones (Integer idPerro){
        return libretaVacunacionCrudRepository.findByIdPerroAndEliminadoIsFalseOrderByFechaAsc(idPerro);
    }

    public boolean save (LibretaVacunacion libretaVacunacion){
        Optional<LibretaVacunacion> libreta=libretaVacunacionCrudRepository.findByIdPerroAndFechaAndEliminadoIsFalse(libretaVacunacion.getIdPerro(),libretaVacunacion.getFecha());
        if(libreta.isEmpty()){
            libretaVacunacion.setEliminado(false);
            libretaVacunacionCrudRepository.save(libretaVacunacion);
            return true;
        }
        return false;
    }
    public boolean update (LibretaVacunacion libretaVacunacion){
        Optional<LibretaVacunacion> libreta = libretaVacunacionCrudRepository.findById(libretaVacunacion.getIdVacunacion());
        if(libreta.isPresent()){
            libretaVacunacionCrudRepository.save(libretaVacunacion);
            return true;
        }
        return false;
    }
    public boolean delete (Integer idLibreta){
        Optional<LibretaVacunacion> libreta = libretaVacunacionCrudRepository.findById(idLibreta);
        if(libreta.isPresent()){
            libreta.get().setEliminado(true);
            libretaVacunacionCrudRepository.save(libreta.get());
            return true;
        }
        return false;
    }
}
