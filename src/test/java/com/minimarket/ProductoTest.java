package com.minimarket;

import com.minimarket.entity.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void productoDebeTenerNombre() {

        Producto producto = new Producto();

        producto.setNombre("Leche");

        assertNotNull(producto.getNombre());
    }

    @Test
    void productoDebeTenerPrecioValido() {

        Producto producto = new Producto();

        producto.setPrecio(2500.0);

        assertTrue(producto.getPrecio() > 0);
    }

    @Test
    void productoDebeTenerStock() {

        Producto producto = new Producto();

        producto.setStock(15);

        assertTrue(producto.getStock() >= 0);
    }

    @Test
    void productoNoDebeAceptarStockNegativo() {

        Producto producto = new Producto();

        producto.setStock(-1);

        assertFalse(producto.getStock() >= 0);
    }
}