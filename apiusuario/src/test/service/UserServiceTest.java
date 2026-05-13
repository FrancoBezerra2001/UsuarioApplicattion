package com.ebac.curso.apiusuario.service;

import com.ebac.curso.apiusuario.model.User;
import com.ebac.curso.apiusuario.repository.UserRepository;
import com.ebac.curso.apiusuario.exception.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    // TESTE 1: Validar Exceção
    @Test
    void deveLancarExcecaoQuandoUsuarioNaoExistir() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserById(99L));
    }

    // TESTE 2: Validar Mock e Verify
    @Test
    void deveRetornarUsuarioComSucessoEVerificarChamada() {
        User mockUser = new User(1L, "João", "joao@email.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

        User resultado = userService.getUserById(1L);

        assertEquals("João", resultado.getNome());
        verify(userRepository).findById(1L); // Garante que chamou o banco corretamente
    }
}
