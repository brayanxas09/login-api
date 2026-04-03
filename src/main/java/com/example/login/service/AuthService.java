package com.example.login.service;

import com.example.login.model.User;
import com.example.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String register(User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return "Datos incompletos";
        }

        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Usuario ya existe";
        }

        userRepository.save(user);
        return "Usuario registrado correctamente";
    }

    public String login(User user) {
        if (userRepository.findByUsernameAndPassword(
                user.getUsername(), user.getPassword()) != null) {
            return "Autenticación satisfactoria";
        }
        return "Error en la autenticación";
    }
}
