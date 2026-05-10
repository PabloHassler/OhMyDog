package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.domain.dto.PaseadorDTO;
import com.veterinaria.ohmydog.domain.repository.PaseadorRepositoryDTO;
import com.veterinaria.ohmydog.persistence.entity.Paseador;
import com.veterinaria.ohmydog.persistence.mapper.PaseadorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class PaseadorRepository implements PaseadorRepositoryDTO {
    @Autowired
    private PaseadorCrudRepository paseador;
    @Autowired
    private PaseadorMapper mapper;

    public Optional<List<Paseador>> getAllPaseadorActivo(){
        return paseador.findByEstadoAndEliminado(true,false);
    }
    public Optional<List<Paseador>> getAllPaseadorInactivo(){
        return paseador.findByEstadoAndEliminado(false,false);
    }
    public Optional<Paseador> isPaseadorBuscado(Integer id, String mail){
        return paseador.findByIdAndMailAndEstado(id,mail,true);
    }
    public Optional<Paseador> existePaseadorActivo(String mail){
        return paseador.findByMailAndEliminado(mail,false);
    }
    public Boolean deleteByCodigo(String codigo, String mail){
        if(paseador.findByCodigo(codigo).isPresent() && Objects.equals(paseador.findByCodigo(codigo).get().getMail(), mail)) {
            paseador.findByCodigo(codigo).get().setEliminado(true);
            paseador.save(paseador.findByCodigo(codigo).get());
            return true;
        }
        else
            return false;
    }
    public Paseador save (Paseador paseadorSave){
        return paseador.save(paseadorSave);
    }

    public void update (Paseador paseadorUpdate){
        if(paseador.existsById(paseadorUpdate.getId())){
            paseador.save(paseadorUpdate);
        }
    }
    public Optional<Paseador> obtenerPaseador(Integer id){
        return paseador.findById(id);
    }

    @Override
    public Optional<List<PaseadorDTO>> getAllPaseadorActivoDTO() {
        Optional<List<Paseador>> paseadores= paseador.findByEstadoAndEliminado(true,false);
        return paseadores.map(cres -> mapper.toPaseadoresDTO(cres));
    }

    @Override
    public Optional<List<PaseadorDTO>> getAllPaseadorInactivoDTO() {
        Optional<List<Paseador>> paseadores=paseador.findByEstadoAndEliminado(false,false);
        return paseadores.map(cres -> mapper.toPaseadoresDTO(cres));
    }

    @Override
    public Optional<PaseadorDTO> listaPaseadores(String mail) {
        return paseador.findByMailAndEliminado(mail,false).map(cuid -> mapper.toPaseadorDTO(cuid));
    }
}
