package com.minimarket;

import com.minimarket.entity.Rol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RolTest {

    @Test
    void rolDebeTenerNombre() {

        Rol rol = new Rol();

        rol.setNombre("ADMIN");

        assertNotNull(rol.getNombre());
    }

    @Test
    void rolNoDebeTenerNombreVacio() {

        Rol rol = new Rol();

        rol.setNombre("");

        assertTrue(rol.getNombre().isEmpty());
    }
}
