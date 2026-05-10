package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.domain.dto.CuidadorDTO;
import com.veterinaria.ohmydog.domain.repository.CuidadorRepositoryDTO;
import com.veterinaria.ohmydog.persistence.entity.Cuidador;
import com.veterinaria.ohmydog.persistence.mapper.CuidadorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CuidadorRepository implements CuidadorRepositoryDTO {
    @Autowired
    private CuidadorCrudRepository cuidador;
    @Autowired
    private CuidadorMapper mapper;

    public Optional<List<Cuidador>> getAllCuidadorActivo(){
        return cuidador.findByEstadoAndEliminado(true,false);
    }
    public Optional<List<Cuidador>> getAllCuidadorInactivo(){
        return cuidador.findByEstadoAndEliminado(false,false);
    }
    public Optional<Cuidador> isCuidadorBuscado(Integer id, String mail){
        return cuidador.findByIdAndMailAndEstado(id,mail,true);
    }
    public Optional<Cuidador> existeCuidadorActivo(String mail){
        return cuidador.findByMailAndEliminado(mail,false);
    }
    public Boolean deleteByCodigo(String codigo, String mail){
        if(cuidador.findByCodigo(codigo).isPresent() && Objects.equals(cuidador.findByCodigo(codigo).get().getMail(), mail)) {
            cuidador.findByCodigo(codigo).get().setEliminado(true);
            cuidador.save(cuidador.findByCodigo(codigo).get());
            return true;
        }
        else
            return false;
    }
    public Cuidador save (Cuidador cuidadorSave){
        return cuidador.save(cuidadorSave);
    }
    public void update (Cuidador cuidadorUpdate){
        if(cuidador.existsById(cuidadorUpdate.getId())){
            cuidador.save(cuidadorUpdate);
        }
    }
    public Optional<Cuidador> obtenerCuidador(Integer id){
        return cuidador.findById(id);
    }

    @Override
    public Optional<List<CuidadorDTO>> getAllCuidadorActivoDTO() {
        Optional<List<Cuidador>> cuidadores= cuidador.findByEstadoAndEliminado(true,false);
        return cuidadores.map(cres -> mapper.toCuidadoresDTO(cres));
    }

    @Override
    public Optional<List<CuidadorDTO>> getAllCuidadorInactivoDTO() {
        Optional<List<Cuidador>> cuidadores=cuidador.findByEstadoAndEliminado(false,false);
        return cuidadores.map(cres -> mapper.toCuidadoresDTO(cres));
    }

    @Override
    public Optional<CuidadorDTO> listaCuidadores(String mail) {
        return cuidador.findByMailAndEliminado(mail,false).map(cuid -> mapper.toCuidadorDTO(cuid));
    }

}
