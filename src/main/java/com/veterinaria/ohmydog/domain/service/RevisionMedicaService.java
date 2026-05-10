package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.RevisionMedicaCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.RevisionMedica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RevisionMedicaService {
    @Autowired
    private RevisionMedicaCrudRepository revisionMedicaCrudRepository;

    public Optional<List<RevisionMedica>> getListaRevisionMedica (Integer idPerro){
        return revisionMedicaCrudRepository.findByIdPerroAndEliminadoIsFalseOrderByFechaAsc(idPerro);
    }

    public boolean save (RevisionMedica revisionMedica){
        Optional<RevisionMedica> revision= revisionMedicaCrudRepository.findByIdPerroAndFechaAndEliminadoIsFalse(revisionMedica.getIdPerro(),revisionMedica.getFecha());
        if(revision.isEmpty()){
            revisionMedica.setEliminado(false);
            revisionMedicaCrudRepository.save(revisionMedica);
            return true;
        }
        return false;
    }

    public boolean update (RevisionMedica revisionMedica){
        Optional<RevisionMedica> revision = revisionMedicaCrudRepository.findById(revisionMedica.getIdRevision());
        if(revision.isPresent()) {
            revisionMedicaCrudRepository.save(revisionMedica);
            return true;
        }
        return false;
    }

    public boolean delete (Integer idRevision){
        Optional<RevisionMedica> revision = revisionMedicaCrudRepository.findById(idRevision);
        if(revision.isPresent()){
            revision.get().setEliminado(true);
            revisionMedicaCrudRepository.save(revision.get());
            return true;
        }
        return false;
    }
}
