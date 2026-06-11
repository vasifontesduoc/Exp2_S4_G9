package com.minimarket;

import com.minimarket.entity.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VentaTest {

    @Test
    void productoDebeTenerStockDisponible() {

        Producto producto = new Producto();

        producto.setNombre("Coca Cola");
        producto.setStock(10);

        assertTrue(producto.getStock() > 0);
    }

    @Test
    void productoSinStockNoDebePermitirse() {

        Producto producto = new Producto();

        producto.setNombre("Pan");
        producto.setStock(0);

        assertFalse(producto.getStock() > 0);
    }

    @Test
    void totalVentaDebeCalcularseCorrectamente() {

        Producto producto1 = new Producto();
        producto1.setPrecio(1500.0);

        Producto producto2 = new Producto();
        producto2.setPrecio(2500.0);

        double total = producto1.getPrecio()
                + producto2.getPrecio();

        assertEquals(4000.0, total);
    }
}
