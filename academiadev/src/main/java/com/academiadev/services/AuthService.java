package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.exceptions.AuthException;
import com.academiadev.models.User;

public class AuthService {

    // Faz login verificando email e senha
    public User login(String email, String senha) {
        return InitialData.getUsers().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.getSenha().equals(senha))
                .findFirst()
                .orElseThrow(() -> new AuthException("Credenciais inválidas!"));
    }
}
