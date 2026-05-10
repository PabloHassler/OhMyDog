package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.domain.service.*;
import com.veterinaria.ohmydog.persistence.entity.*;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/historial")
@AllArgsConstructor
public class HistorialMedicoController {
    @Autowired
    private PerroService perroService;
    @Autowired
    private RevisionMedicaService revisionMedicaService;
    @Autowired
    private LibretaVacunacionService libretaVacunacionService;
    @Autowired
    private DesparasitacionService desparasitacionService;
    @Autowired
    private CastracionService castracionService;
    @Autowired
    private MailService mailService;

    //EndPoints de Revisiones Medicas
    @GetMapping("/revisionesMedicas/{idPerro}")
    public ResponseEntity<List<RevisionMedica>> getRevisiones (@PathVariable("idPerro") Integer idPerro){
        return revisionMedicaService.getListaRevisionMedica(idPerro)
                .map(revision -> new ResponseEntity<>(revision, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/saveRevision/{idPerro}")
    public ResponseEntity<?> saveRevision (@PathVariable("idPerro") Integer idPerro,@RequestBody RevisionMedica revisionMedica){
        revisionMedica.setIdPerro(idPerro);
        if(revisionMedicaService.save(revisionMedica)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updateRevision")
    public ResponseEntity<?> updateRevision (@RequestBody RevisionMedica revisionMedica){
        if(revisionMedicaService.update(revisionMedica)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteRevision/{idRevision}")
    public ResponseEntity<?> deleteRevision (@PathVariable("idRevision") Integer idRevision){
        if(revisionMedicaService.delete(idRevision)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints de Vacunaciones
    @GetMapping("/vacunaciones/{idPerro}")
    public ResponseEntity<List<LibretaVacunacion>> getVacunaciones (@PathVariable("idPerro") Integer idPerro){
        return libretaVacunacionService.getVacunaciones(idPerro)
                .map(vacuna -> new ResponseEntity<>(vacuna, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/saveVacunacion/{idPerro}")
    public ResponseEntity<?> saveVacunacion (@PathVariable("idPerro") Integer idPerro,@RequestBody LibretaVacunacion libretaVacunacion){
        libretaVacunacion.setIdPerro(idPerro);
        if(libretaVacunacionService.save(libretaVacunacion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updateVacunacion")
    public ResponseEntity<?> updateVacunacion (@RequestBody LibretaVacunacion libretaVacunacion){
        if(libretaVacunacionService.update(libretaVacunacion)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteVacunacion/{idVacunacion}")
    public ResponseEntity<?> deleteVacunacion (@PathVariable("idVacunacion") Integer idVacunacion){
        if(libretaVacunacionService.delete(idVacunacion)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints Desparasitaciones
    @GetMapping("/desparasitaciones/{idPerro}")
    public ResponseEntity<?> getDesparasitaciones (@PathVariable("idPerro") Integer idPerro){
        return desparasitacionService.getDesparacitados(idPerro)
                .map(desp -> new ResponseEntity<>(desp, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/saveDesparasitacion/{idPerro}")
    public ResponseEntity<?> saveDesparasitacion (@PathVariable("idPerro") Integer idPerro,@RequestBody Desparasitacion desparasitacion){
        desparasitacion.setIdPerro(idPerro);
        if(desparasitacionService.save(desparasitacion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updateDesparasitacion")
    public ResponseEntity<?> updateDesparasitacion (@RequestBody Desparasitacion desparasitacion){
        if(desparasitacionService.update(desparasitacion)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/deleteDesparasitacion/{idDesparasitacion}")
    public ResponseEntity<?> deleteDesparasitacion (@PathVariable("idDesparasitacion") Integer id){
        if(desparasitacionService.delete(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints Castracion
    @GetMapping("/castracion/{idPerro}")
    public ResponseEntity<Castracion> getCastracion (@PathVariable("idPerro") Integer idPerro){
        return castracionService.getCastracion(idPerro)
                .map(castracion -> new ResponseEntity<>(castracion, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/saveCastracion/{idPerro}")
    public ResponseEntity<?> saveCastracion (@PathVariable("idPerro") Integer idPerro,@RequestBody Castracion castracion){
        castracion.setIdPerro(idPerro);
        if(castracionService.save(castracion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/updateCastracion")
    public ResponseEntity<?> updateCastracion (@RequestBody Castracion castracion){
        if(castracionService.update(castracion)){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    //Lo mismo pero para los turnos

    @PostMapping("/saveRevisionTurno/{observacion}")
    public ResponseEntity<?> saveRevisionTurno (@RequestBody Turno turno, @PathVariable("observacion") String observacion){
        RevisionMedica revisionMedica = new RevisionMedica();
        Optional<List<Perro>> perros = perroService.getPerrosMail(turno.getUsername());
        Optional<Perro> perroEncontrado = perros
                .flatMap(listaPerros -> listaPerros.stream()
                        .filter(perro -> turno.getPerro().equals(perro.getNombre()))
                        .findFirst());
        if(perroEncontrado.isPresent()){
            revisionMedica.setFecha(turno.getFecha());
            revisionMedica.setIdPerro(perroEncontrado.get().getIdPerro());
            revisionMedica.setPerro(perroEncontrado.get());
            revisionMedica.setObservacion(observacion);
        }

        if(perroEncontrado.isPresent() && revisionMedicaService.save(revisionMedica)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints de Vacunaciones
    @PostMapping("/saveVacunacionTurno/{marca}/{dosis}/{lote}/{tipo}")
    public ResponseEntity<?> saveVacunacionTurno (@RequestBody Turno turno, @PathVariable("marca") String marca,@PathVariable("dosis") String dosis,@PathVariable("lote") String lote,@PathVariable("tipo") String tipo){
        LibretaVacunacion libretaVacunacion = new LibretaVacunacion();
        Optional<List<Perro>> perros = perroService.getPerrosMail(turno.getUsername());
        Optional<Perro> perroEncontrado = perros
                .flatMap(listaPerros -> listaPerros.stream()
                        .filter(perro -> turno.getPerro().equals(perro.getNombre()))
                        .findFirst());
        if(perroEncontrado.isPresent()){
            libretaVacunacion.setFecha(turno.getFecha());
            libretaVacunacion.setIdPerro(perroEncontrado.get().getIdPerro());
            libretaVacunacion.setPerro(perroEncontrado.get());
            libretaVacunacion.setMarca(marca);
            libretaVacunacion.setDosis(dosis);
            libretaVacunacion.setLote(lote);
            libretaVacunacion.setTipo(tipo);
        }

        if(perroEncontrado.isPresent() && libretaVacunacionService.save(libretaVacunacion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints Desparasitaciones
    @PostMapping("/saveDesparasitacionTurno/{marca}/{dosis}")
    public ResponseEntity<?> saveDesparasitacionTurno (@RequestBody Turno turno,@PathVariable("marca") String marca,@PathVariable("dosis") String dosis ){
        Desparasitacion desparasitacion =new Desparasitacion();
        Optional<List<Perro>> perros = perroService.getPerrosMail(turno.getUsername());
        Optional<Perro> perroEncontrado = perros
                .flatMap(listaPerros -> listaPerros.stream()
                        .filter(perro -> turno.getPerro().equals(perro.getNombre()))
                        .findFirst());
        if(perroEncontrado.isPresent()){
            desparasitacion.setMarca(marca);
            desparasitacion.setDosis(dosis);
            desparasitacion.setFecha(turno.getFecha());
            desparasitacion.setPerro(perroEncontrado.get());
            desparasitacion.setIdPerro(perroEncontrado.get().getIdPerro());
        }
        if(perroEncontrado.isPresent() && desparasitacionService.save(desparasitacion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //EndPoints Castracion
    @PostMapping("/saveCastracionTurno")
    public ResponseEntity<?> saveCastracionTurno (@RequestBody Turno turno){
        Castracion castracion =new Castracion();
        Optional<List<Perro>> perros = perroService.getPerrosMail(turno.getUsername());
        Optional<Perro> perroEncontrado = perros
                .flatMap(listaPerros -> listaPerros.stream()
                        .filter(perro -> turno.getPerro().equals(perro.getNombre()))
                        .findFirst());
        if(perroEncontrado.isPresent()){
            castracion.setFecha(turno.getFecha());
            castracion.setIdPerro(perroEncontrado.get().getIdPerro());
            castracion.setPerro(perroEncontrado.get());
        }
        if(perroEncontrado.isPresent() && castracionService.save(castracion)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


}
