package com.ebac.curso.apiusuario.controller;

import com.ebac.curso.apiusuario.model.User;
import com.ebac.curso.apiusuario.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users") // Define que todos os métodos aqui começam com /users
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}") // Define o endpoint GET /users/{id}
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        // Chama o service. Se o service lançar a exceção, o Spring interrompe aqui.
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }
}