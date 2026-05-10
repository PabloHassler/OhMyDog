package com.veterinaria.ohmydog.domain.service;

import com.veterinaria.ohmydog.persistence.crud.UsuarioCrudRepository;
import com.veterinaria.ohmydog.persistence.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserSecurityService implements UserDetailsService {
    @Autowired
    private UsuarioCrudRepository usuarioRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("El usuario "+username+" no se encontro"));
        if(Objects.equals(usuario.getRole(), "ADMIN")){
            return User.builder()
                    .username(usuario.getUsername())
                    .password(usuario.getPassword())
                    .roles("ADMIN")
                    .accountLocked(usuario.getLocked())
                    .build();
        }
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles("CUSTOMER")
                .accountLocked(usuario.getLocked())
                .build();
    }
    public String getRol(String username){
        Optional<Usuario> usuario =usuarioRepository.findByUsername(username);
        if (usuario.isPresent()){
            return usuario.get().getRole();
        }
        return "";
    }
}
