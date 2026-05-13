package com.ebac.curso.apiusuario.service;

import com.ebac.curso.apiusuario.model.User;
import com.ebac.curso.apiusuario.repository.UserRepository;
import com.ebac.curso.apiusuario.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com ID: " + id));
    }
}