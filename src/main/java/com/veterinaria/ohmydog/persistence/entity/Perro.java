package com.veterinaria.ohmydog.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "perros")
public class Perro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_perro", nullable = false)
    private Integer idPerro;

    @Column(name="id_usuario", nullable = false)
    private Integer idUsuario;

    private String nombre;
    private String raza;

    @Column (columnDefinition = "Decimal(4,1)")
    private Double peso;

    private Integer edad;
    private String color;

    @Column (columnDefinition = "Decimal(4,1)")
    private Double altura;

    private String sexo;

    @Column(name="lugar_nacimiento")
    private String lugarDeNacimiento;

    @Column(name="fecha_nacimiento")
    private LocalDate fechaDeNacimiento;

    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_usuario", insertable = false, updatable = false)
    @JsonIgnore
    private Usuario usuario;

    @OneToMany (mappedBy = "perro")
    @JsonIgnore
    private List<LibretaVacunacion> vacunaciones;

    @OneToMany (mappedBy = "perro")
    @JsonIgnore
    private  List<Desparasitacion> desparasitaciones;

    @OneToMany (mappedBy = "perro")
    @JsonIgnore
    private List<RevisionMedica> revisiones;

    @OneToMany (mappedBy = "perro")
    @JsonIgnore
    private List<Castracion> castracion;

}

