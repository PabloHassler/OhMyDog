package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.domain.dto.PerroEncontradoDTO;
import com.veterinaria.ohmydog.domain.repository.PerroEncontradoRepositoryDTO;
import com.veterinaria.ohmydog.persistence.crud.PerroEncontradoRepository;
import com.veterinaria.ohmydog.persistence.entity.PerroEncontrado;
import com.veterinaria.ohmydog.persistence.mapper.PerroEncontradoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerroEncontradoService {
    @Autowired
    private PerroEncontradoRepository perroEncontradoRepository;
    @Autowired
    private PerroEncontradoRepositoryDTO perroEncontradoRepositoryDTO;
    @Autowired
    private PerroEncontradoMapper mapper;

    public Optional<List<PerroEncontradoDTO>> getAllEncontradoActivoDTO(){
        return perroEncontradoRepositoryDTO.getAllEncontradoActivoDTO();
    }
    public Optional<List<PerroEncontradoDTO>> getAllEncontradoInactivoDTO(){
        return perroEncontradoRepositoryDTO.getAllEncontradoInactivoDTO();
    }
    public Optional<List<PerroEncontradoDTO>> listaBuscados(String mail){
        return perroEncontradoRepositoryDTO.listaBuscados(mail);
    }
    public PerroEncontradoDTO save(PerroEncontradoDTO perroEncontradoSave, Boolean estado){
        PerroEncontrado perroBuscado = mapper.toPerroEncontrado(perroEncontradoSave);
        perroBuscado.setEliminado(false);
        perroBuscado.setEstado(estado);
        perroBuscado.setCodigo(GeneradorDeCodigos.getRandomString());
        return mapper.toPerroEncontradoDTO(perroEncontradoRepository.save(perroBuscado));
    }
    public boolean delete (Integer id, String mail) {
        Optional<PerroEncontrado> perroEncontrado = perroEncontradoRepository.isPerroEncontrado(id, mail);
        if (perroEncontrado.isPresent()){
            perroEncontrado.get().setEliminado(true);
            perroEncontradoRepository.save(perroEncontrado.get());
            return true;
        }
        return false;
    }
    public void update (PerroEncontradoDTO perroEncontradoUpdate){
        PerroEncontrado perroEncontrado = mapper.toPerroEncontrado(perroEncontradoUpdate);
        perroEncontradoRepository.update(perroEncontrado);
    }
    public Optional<PerroEncontrado> isPerroEncontrado(Integer id,String mail){
        return perroEncontradoRepository.isPerroEncontrado(id,mail);
    }
    public Boolean deleteForCodigo(String codigo, String mail){
        return perroEncontradoRepository.deleteForCodigo(codigo,mail);
    }
    public Boolean saveAdmin (Integer id){
        Optional<PerroEncontrado> perroBuscado = perroEncontradoRepository.obtenerPerroEncontrado(id);
        if(perroBuscado.isPresent()){
            perroBuscado.get().setEstado(true);
            perroEncontradoRepository.save(perroBuscado.get());
            return true;
        }
        return false;
    }
}
