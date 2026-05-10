package com.veterinaria.ohmydog.configuracion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    private final JwtFilter jwtFilter;
    @Autowired
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .cors().and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
                .authorizeHttpRequests()
                //permite todos los permisos
                .antMatchers("/media/**","/auth/**").permitAll()
                .antMatchers("/**/usuarios","/**/listaActivos/*", "/**/deleteNoRegistrado/{auth}/{mail}","/**/usuarioSave", "/**/authDelete/**").permitAll()
                .antMatchers("/turnos/adminSave/{id}/{fecha}/{hora}","/turnos/usuarioUpdate","/**/contacto/{mailUsuario}/{nombre}/{mailReceptor}","/adopcion/perrosEnAdopcion").permitAll()
                //permisos para clientes
                .antMatchers("/adopcion/perrosEnAdopcionPorMail/{mail}","/adopcion/guardar","/adopcion/deleteAdopcion/{id}","/adopcion/deletePorAdopcion/{id}").hasAnyRole("CUSTOMER")
                //permisos para admins y clientes
                .antMatchers("/**/delete/{id}/{mail}","/turnos/saveUsuario","/turnos/usuarioUpdate/{id}","/turnos/usuarios/{mail}","/clientes/updatePassword/{id}/{password}","/perros/listarPerrosMail/{mail}","/usuario/getUsuario/{username}","/turnos/adminDelete/{id}","/turnos/usuarioUpdate/{id}").hasAnyRole("ADMIN", "CUSTOMER")
                //permisos para admins
                .antMatchers("/clientes/listarUsuarios","/clientes/updateUsuario","/clientes/saveUsuario","/clientes/deleteUsuario/{id}").hasAnyRole("ADMIN")
                .antMatchers("/perros/listarPerros/{idUsuario}","/perros/savePerro/{idUsuario}","/perros/updatePerro","/perros/deletePerro/{idPerro}").hasAnyRole("ADMIN")
                .antMatchers("/**/admin", "/**/adminSave","/**/adminDelete","/tunos/adminPendientes","/turnos/adminAceptados","/historial/**").hasAnyRole("ADMIN")
                .anyRequest()
                .authenticated()
                .and()
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
