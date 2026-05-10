package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.domain.dto.PerroBuscadoDTO;
import com.veterinaria.ohmydog.domain.repository.PerroBuscadoRepositoryDTO;
import com.veterinaria.ohmydog.persistence.crud.PerroBuscadoRepository;
import com.veterinaria.ohmydog.persistence.entity.Cuidador;
import com.veterinaria.ohmydog.persistence.entity.PerroBuscado;
import com.veterinaria.ohmydog.persistence.mapper.PerroBuscadoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerroBuscadoService {
    @Autowired
    private PerroBuscadoRepository perroBuscadoRepository;
    @Autowired
    private PerroBuscadoRepositoryDTO perroBuscadoRepositoryDTO;
    @Autowired
    private PerroBuscadoMapper mapper;

    public Optional<List<PerroBuscadoDTO>> getAllBuscadoActivoDTO(){
        return perroBuscadoRepositoryDTO.getAllBuscadoActivoDTO();
    }
    public Optional<List<PerroBuscadoDTO>> getAllBuscadoInactivoDTO(){
        return perroBuscadoRepositoryDTO.getAllBuscadoInactivoDTO();
    }
    public PerroBuscadoDTO save(PerroBuscadoDTO perroBuscadoSave, Boolean estado){
        PerroBuscado perroBuscado = mapper.toPerroBuscado(perroBuscadoSave);
        perroBuscado.setEliminado(false);
        perroBuscado.setEstado(estado);
        perroBuscado.setCodigo(GeneradorDeCodigos.getRandomString());
        return mapper.toPerroBuscadoDTO(perroBuscadoRepository.save(perroBuscado));
    }
    public boolean delete (Integer id, String mail) {
        Optional<PerroBuscado> perroBuscado = perroBuscadoRepository.isPerroBuscado(id, mail);
        if (perroBuscado.isPresent()){
            perroBuscado.get().setEliminado(true);
            perroBuscadoRepository.save(perroBuscado.get());
            return true;
        }
        return false;
    }
    public void update (PerroBuscadoDTO perroBuscadoUpdate){
        PerroBuscado perroBuscado = mapper.toPerroBuscado(perroBuscadoUpdate);
        perroBuscadoRepository.update(perroBuscado);
    }
    public Optional<PerroBuscado> isPerroBuscado(Integer id,String mail){
        return perroBuscadoRepository.isPerroBuscado(id,mail);
    }
    public Boolean deleteForCodigo(String codigo, String mail){
        return perroBuscadoRepository.deleteForCodigo(codigo,mail);
    }
    public Boolean saveAdmin (Integer id){
        Optional<PerroBuscado> perroBuscado = perroBuscadoRepository.obtenerPerroBuscado(id);
        if(perroBuscado.isPresent()){
            perroBuscado.get().setEstado(true);
            perroBuscadoRepository.save(perroBuscado.get());
            return true;
        }
        return false;
    }
    public Optional<List<PerroBuscadoDTO>> listaBuscados(String mail){
        return perroBuscadoRepositoryDTO.listaBuscados(mail);
    }
}
