package com.veterinaria.ohmydog.domain.service;

import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ValidacionService {
    public Boolean mailValidacion(String mail){
        // Patrón para validar el email
        Pattern pattern = Pattern
                .compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                        + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

        Matcher mather = pattern.matcher(mail);
        return mather.find();
    }

    public Boolean telefonoValidacion (String telefono){
        try {
            Integer.parseInt(telefono);
            return true;
        } catch (NumberFormatException excepcion) {
            return false;
        }
    }

    public Boolean passwordValidacion(String password){
        // Contraseña de 8-16 caracteres con al menos un dígito, al menos uno
        // letra minúscula, al menos una letra mayúscula, al menos una
        // caracter especial sin espacios en blanco
        Pattern pattern = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,16}$");

        return pattern.matcher(password).matches();
    }

    //no estoy seguro de que ande bien
    public Boolean caracteresValidacion(String cadena){
        Pattern rango = Pattern.compile("[^A-Za-z ]");

        Matcher cadenaValida = rango.matcher(cadena);

        return !cadenaValida.find();
    }
}
