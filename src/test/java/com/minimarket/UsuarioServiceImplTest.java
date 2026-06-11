package com.minimarket;

import com.minimarket.entity.Usuario;
import com.minimarket.repository.UsuarioRepository;
import com.minimarket.service.impl.UsuarioServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void debeListarUsuarios() {

        List<Usuario> usuarios = new ArrayList<>();

        Usuario usuario = new Usuario();
        usuario.setUsername("valeria");

        usuarios.add(usuario);

        when(usuarioRepository.findAll())
                .thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.findAll();

        assertEquals(1, resultado.size());

        verify(usuarioRepository).findAll();
    }

    @Test
    void debeBuscarUsuarioPorId() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findById(1L);

        assertTrue(resultado.isPresent());

        verify(usuarioRepository).findById(1L);
    }

    @Test
    void debeGuardarUsuario() {

        Usuario usuario = new Usuario();
        usuario.setUsername("vale");

        when(usuarioRepository.save(usuario))
                .thenReturn(usuario);

        Usuario resultado = usuarioService.save(usuario);

        assertEquals("vale",
                resultado.getUsername());

        verify(usuarioRepository).save(usuario);
    }

    @Test
    void debeEliminarUsuario() {

        usuarioService.deleteById(1L);

        verify(usuarioRepository)
                .deleteById(1L);
    }
}
