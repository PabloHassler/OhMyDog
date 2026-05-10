package com.veterinaria.ohmydog.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_usuario", nullable = false)
    private Integer idUsuario;

    private String nombre;
    private String apellido;
    private String dni;
    private String direccion;
    private String mail;
    private String telefono;

    @Column(nullable = false, length = 50)
    private String username;
    @Column(nullable = false, length = 200)
    private String password;
    @Column(nullable = false)
    private Boolean locked;
    @Column(nullable = false)
    private String role;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Perro> perros;

}
