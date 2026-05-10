package com.veterinaria.ohmydog.controller;

import com.veterinaria.ohmydog.configuracion.JwtUtil;
import com.veterinaria.ohmydog.domain.dto.LoginDTO;
import com.veterinaria.ohmydog.domain.service.UserSecurityService;
import com.veterinaria.ohmydog.domain.service.UsuarioService;
import com.veterinaria.ohmydog.persistence.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserSecurityService userSecurityService;
    private final UsuarioService usuarioService;
    @Autowired
    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserSecurityService userSecurityService, UsuarioService usuarioService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userSecurityService = userSecurityService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<String[]> login (@RequestBody LoginDTO loginDTO){
        UsernamePasswordAuthenticationToken login = new UsernamePasswordAuthenticationToken(loginDTO.getUsername(),loginDTO.getPassword());
        Authentication authentication = authenticationManager.authenticate(login);
        String jwt ="Bearer "+ jwtUtil.create(loginDTO.getUsername());
        String rol=userSecurityService.getRol(loginDTO.getUsername());
        String[] response= new String[2];
        response[0]=jwt;
        response[1]=rol;
        return ResponseEntity.ok().header( HttpHeaders.AUTHORIZATION, jwt ).body(response);
    }

}
