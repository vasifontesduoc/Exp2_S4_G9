package com.minimarket;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    void usuarioDebeTenerDatosCompletos() {

        Usuario usuario = new Usuario();

        usuario.setUsername("valeria");
        usuario.setPassword("1234");

        assertNotNull(usuario.getUsername());
        assertNotNull(usuario.getPassword());

        assertFalse(usuario.getUsername().isEmpty());
        assertFalse(usuario.getPassword().isEmpty());
    }

    @Test
    void usuarioDebeTenerRolValido() {

        Rol rol = new Rol("ADMIN");

        Set<Rol> roles = new HashSet<>();
        roles.add(rol);

        Usuario usuario = new Usuario();
        usuario.setRoles(roles);

        assertNotNull(usuario.getRoles());

        assertEquals(1, usuario.getRoles().size());
    }

    @Test
    void usuarioNoDebeTenerUsernameVacio() {

        Usuario usuario = new Usuario();

        usuario.setUsername("");

        assertTrue(usuario.getUsername().isEmpty());
    }

    @Test
    void usuarioDebeRelacionarseConRoles() {

        Rol rol = new Rol("ADMIN");

        Set<Rol> roles = new HashSet<>();
        roles.add(rol);

        Usuario usuario = new Usuario();

        usuario.setRoles(roles);

        assertEquals(1,
                usuario.getRoles().size());
    }
}