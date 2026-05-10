package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.domain.dto.PerroEncontradoDTO;
import com.veterinaria.ohmydog.domain.repository.PerroEncontradoRepositoryDTO;
import com.veterinaria.ohmydog.persistence.entity.PerroEncontrado;
import com.veterinaria.ohmydog.persistence.mapper.PerroEncontradoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class PerroEncontradoRepository implements PerroEncontradoRepositoryDTO {
    @Autowired
    private PerroEncontradoCrudRepository perroEncontrado;
    @Autowired
    private PerroEncontradoMapper mapper;

    public Optional<PerroEncontrado> isPerroEncontrado(Integer id,String mail){
        return perroEncontrado.findByIdAndMail(id,mail);
    }

    public Boolean deleteForCodigo(String codigo, String mail){
        if(perroEncontrado.findByCodigo(codigo).isPresent() && Objects.equals(perroEncontrado.findByCodigo(codigo).get().getMail(), mail)) {
            perroEncontrado.findByCodigo(codigo).get().setEliminado(true);
            perroEncontrado.save(perroEncontrado.findByCodigo(codigo).get());
            return true;
        }
        else
            return false;
    }

    public PerroEncontrado save(PerroEncontrado perroEncontradoSave){
        return perroEncontrado.save(perroEncontradoSave);
    }
    public void update (PerroEncontrado perroEncontradoUpdate){
        if(perroEncontrado.existsById(perroEncontradoUpdate.getId())){
            perroEncontrado.save(perroEncontradoUpdate);
        }
    }
    public Optional<PerroEncontrado> obtenerPerroEncontrado(Integer id){
        return perroEncontrado.findById(id);
    }

    @Override
    public Optional<List<PerroEncontradoDTO>> getAllEncontradoActivoDTO() {
        Optional<List<PerroEncontrado>> perrosEncontrado = perroEncontrado.findByEstado(false);
        return perrosEncontrado.map(perBus -> mapper.toPerrosEncontradosDTO(perBus));
    }

    @Override
    public Optional<List<PerroEncontradoDTO>> getAllEncontradoInactivoDTO() {
        Optional<List<PerroEncontrado>> perrosEncontrado = perroEncontrado.findByEliminado(false);
        return perrosEncontrado.map(perBus -> mapper.toPerrosEncontradosDTO(perBus));
    }

    @Override
    public Optional<List<PerroEncontradoDTO>> listaBuscados(String mail) {
        Optional<List<PerroEncontrado>> perrosEncontrado = perroEncontrado.findByMailAndEliminado(mail,false);
        return perrosEncontrado.map(perBus -> mapper.toPerrosEncontradosDTO(perBus));
    }
}
