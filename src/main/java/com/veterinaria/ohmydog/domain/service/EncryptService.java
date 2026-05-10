package com.veterinaria.ohmydog.domain.service;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class EncryptService {
    public static String encryptPassword(String password) {
        return BCrypt.hashpw(password,BCrypt.gensalt());
    }
}
