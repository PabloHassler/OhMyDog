package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.domain.dto.PaseadorDTO;
import com.veterinaria.ohmydog.domain.repository.PaseadorRepositoryDTO;
import com.veterinaria.ohmydog.persistence.crud.PaseadorRepository;
import com.veterinaria.ohmydog.persistence.entity.Paseador;
import com.veterinaria.ohmydog.persistence.mapper.PaseadorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaseadorService {
    @Autowired
    private PaseadorRepository paseadorRepository;
    @Autowired
    private PaseadorRepositoryDTO paseadorRepositoryDTO;
    @Autowired
    private PaseadorMapper mapper;

    public Optional<List<PaseadorDTO>> getAllPaseadorActivoDTO(){
        return paseadorRepositoryDTO.getAllPaseadorActivoDTO();
    }
    public Optional<List<PaseadorDTO>> getAllPaseadorInactivoDTO(){
        return paseadorRepositoryDTO.getAllPaseadorInactivoDTO();
    }
    public PaseadorDTO save (PaseadorDTO paseadorSave) {
        if (paseadorRepository.existePaseadorActivo(paseadorSave.getMail()).isEmpty()){
            Paseador paseador = mapper.toPaseador(paseadorSave);
            paseador.setEliminado(false);
            paseador.setEstado(false);
            paseador.setCodigo(GeneradorDeCodigos.getRandomString());
            return mapper.toPaseadorDTO(paseadorRepository.save(paseador));
        }
        return paseadorSave;
    }
    public Boolean saveAdmin (Integer id){
        Optional<Paseador> paseador = paseadorRepository.obtenerPaseador(id);
        if(paseador.isPresent()){
            paseador.get().setEstado(true);
            paseadorRepository.save(paseador.get());
            return true;
        }
        return false;
    }
    public boolean delete (Integer id){
        Optional<Paseador> paseador = paseadorRepository.obtenerPaseador(id);
        if(paseador.isPresent()){
            paseador.get().setEliminado(true);
            paseador.get().setEstado(false);
            paseadorRepository.save(paseador.get());
            return true;
        }
        return false;
    }
    public void update (PaseadorDTO paseadorUpdate){
        Paseador paseador = mapper.toPaseador(paseadorUpdate);
        paseadorRepository.update(paseador);
    }
    public String obtenerMail(Integer id){
        Optional<Paseador> paseador=paseadorRepository.obtenerPaseador(id);
        if(paseador.isPresent()){
            return paseador.get().getMail();
        }
        return "";
    }
    public Optional<Paseador> isPaseadorBuscado(Integer id, String mail){
        return paseadorRepository.isPaseadorBuscado(id,mail);
    }
    public Boolean deleteByCodigo(String codigo, String mail){
        return paseadorRepository.deleteByCodigo(codigo,mail);
    }

    public Optional<PaseadorDTO> listaPaseadores(String mail){
        return paseadorRepository.listaPaseadores(mail);
    }
}
