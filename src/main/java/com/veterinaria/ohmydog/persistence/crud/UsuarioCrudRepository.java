package com.veterinaria.ohmydog.persistence.crud;

import com.veterinaria.ohmydog.persistence.entity.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioCrudRepository extends CrudRepository<Usuario, Integer> {
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByUsernameAndLockedFalse(String username);
    Optional<Usuario> findByDniAndLockedFalse(String dni);
    Optional<List<Usuario>> findByRoleAndLockedFalse (String role);
}
