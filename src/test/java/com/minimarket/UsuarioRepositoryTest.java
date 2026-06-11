package com.minimarket;

import com.minimarket.entity.Usuario;
import com.minimarket.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioRepositoryTest {

    @Test
    void buscarUsuarioPorUsername() {

        UsuarioRepository usuarioRepository = Mockito.mock(UsuarioRepository.class);

        Usuario usuario = new Usuario();

        usuario.setUsername("valeria");

        when(usuarioRepository.findByUsername("valeria"))
                .thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioRepository.findByUsername("valeria");

        assertTrue(resultado.isPresent());

        assertEquals("valeria",
                resultado.get().getUsername());

        verify(usuarioRepository)
                .findByUsername("valeria");
    }
}