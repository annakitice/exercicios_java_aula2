package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.exceptions.BusinessException;
import com.academiadev.models.User;

import java.util.List;

public class UserService {

    public List<User> listarUsuarios() {
        return InitialData.getUsers();
    }

    public User buscarPorEmail(String email) {
        return InitialData.getUsers().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseThrow(() -> new BusinessException("Usuário não encontrado com email: " + email));
    }

    public void adicionarUsuario(User user) {
        boolean existe = InitialData.getUsers().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(user.getEmail()));
        if (existe) {
            throw new BusinessException("Já existe um usuário com esse email: " + user.getEmail());
        }
        InitialData.getUsers().add(user);
    }
}
