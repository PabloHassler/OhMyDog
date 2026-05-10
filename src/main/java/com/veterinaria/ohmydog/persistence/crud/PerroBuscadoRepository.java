package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.domain.dto.PerroBuscadoDTO;
import com.veterinaria.ohmydog.domain.repository.PerroBuscadoRepositoryDTO;
import com.veterinaria.ohmydog.persistence.entity.Cuidador;
import com.veterinaria.ohmydog.persistence.entity.PerroBuscado;
import com.veterinaria.ohmydog.persistence.mapper.PerroBuscadoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class PerroBuscadoRepository implements PerroBuscadoRepositoryDTO {
    @Autowired
    private PerroBuscadoCrudRepository perroBuscado;
    @Autowired
    private PerroBuscadoMapper mapper;
    public Optional<PerroBuscado> isPerroBuscado(Integer id,String mail){
        return perroBuscado.findByIdAndMail(id,mail);
    }

    public Boolean deleteForCodigo(String codigo, String mail){
        if(perroBuscado.findByCodigo(codigo).isPresent() && Objects.equals(perroBuscado.findByCodigo(codigo).get().getMail(), mail)) {
            perroBuscado.findByCodigo(codigo).get().setEliminado(true);
            perroBuscado.save(perroBuscado.findByCodigo(codigo).get());
            return true;
        }
        else
            return false;
    }

    public PerroBuscado save(PerroBuscado perroBuscadoSave){
        return perroBuscado.save(perroBuscadoSave);
    }
    public void update (PerroBuscado perroBuscadoUpdate){
        if(perroBuscado.existsById(perroBuscadoUpdate.getId())){
            perroBuscado.save(perroBuscadoUpdate);
        }
    }
    public Optional<PerroBuscado> obtenerPerroBuscado(Integer id){
        return perroBuscado.findById(id);
    }

    @Override
    public Optional<List<PerroBuscadoDTO>> getAllBuscadoActivoDTO() {
        Optional<List<PerroBuscado>> perrosBuscados = perroBuscado.findByEstado(false);
        return perrosBuscados.map(perBus -> mapper.toPerrosBuscadosDTO(perBus));
    }

    @Override
    public Optional<List<PerroBuscadoDTO>> getAllBuscadoInactivoDTO() {
        Optional<List<PerroBuscado>> perrosBuscados = perroBuscado.findByEliminado(false);
        return perrosBuscados.map(perBus -> mapper.toPerrosBuscadosDTO(perBus));
    }

    @Override
    public Optional<List<PerroBuscadoDTO>> listaBuscados(String mail) {
        Optional<List<PerroBuscado>> perrosBuscados = perroBuscado.findByMailAndEliminado(mail,false);
        return perrosBuscados.map(perBus->mapper.toPerrosBuscadosDTO(perBus));
    }

}
