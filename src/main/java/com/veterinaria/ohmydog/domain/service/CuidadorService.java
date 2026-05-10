package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.domain.dto.CuidadorDTO;
import com.veterinaria.ohmydog.domain.repository.CuidadorRepositoryDTO;
import com.veterinaria.ohmydog.persistence.crud.CuidadorRepository;
import com.veterinaria.ohmydog.persistence.entity.Cuidador;
import com.veterinaria.ohmydog.persistence.mapper.CuidadorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuidadorService {
    @Autowired
    private CuidadorRepository cuidadorRepository;
    @Autowired
    private CuidadorRepositoryDTO cuidadorRepositoryDTO;
    @Autowired
    private CuidadorMapper mapper;

    public Optional<List<CuidadorDTO>> getAllCuidadorActivoDTO(){
        return cuidadorRepositoryDTO.getAllCuidadorActivoDTO();
    }
    public Optional<List<CuidadorDTO>> getAllCuidadorInactivoDTO(){
        return cuidadorRepositoryDTO.getAllCuidadorInactivoDTO();
    }
    public CuidadorDTO save (CuidadorDTO cuidadorSave) {
        if (cuidadorRepository.existeCuidadorActivo(cuidadorSave.getMail()).isEmpty()){
            Cuidador cuidador = mapper.toCuidador(cuidadorSave);
            cuidador.setEliminado(false);
            cuidador.setEstado(false);
            cuidador.setCodigo(GeneradorDeCodigos.getRandomString());
            return mapper.toCuidadorDTO(cuidadorRepository.save(cuidador));
        }
        return cuidadorSave;
    }
    public Boolean saveAdmin (Integer id){
        Optional<Cuidador> cuidador = cuidadorRepository.obtenerCuidador(id);
        if(cuidador.isPresent()){
            cuidador.get().setEstado(true);
            cuidadorRepository.save(cuidador.get());
            return true;
        }
        return false;
    }
    public boolean delete (Integer id){
        Optional<Cuidador> cuidador = cuidadorRepository.obtenerCuidador(id);
        if(cuidador.isPresent()){
            cuidador.get().setEliminado(true);
            cuidador.get().setEstado(false);
            cuidadorRepository.save(cuidador.get());
            return true;
        }
        return false;
    }
    public void update (CuidadorDTO cuidadorUpdate){
        Cuidador cuidador = mapper.toCuidador(cuidadorUpdate);
        cuidadorRepository.update(cuidador);
    }
    public String obtenerMail(Integer id){
        Optional<Cuidador> cuidador=cuidadorRepository.obtenerCuidador(id);
        if(cuidador.isPresent()){
            return cuidador.get().getMail();
        }
        return "";
    }
    public Optional<Cuidador> isCuidadorBuscado(Integer id, String mail){
        return cuidadorRepository.isCuidadorBuscado(id,mail);
    }
    public Boolean deleteByCodigo(String codigo, String mail){
        return cuidadorRepository.deleteByCodigo(codigo,mail);
    }

    public Optional<CuidadorDTO> listaCuidadores(String mail){
        return cuidadorRepository.listaCuidadores(mail);
    }
}
