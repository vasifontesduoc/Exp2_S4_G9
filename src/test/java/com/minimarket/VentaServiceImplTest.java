package com.minimarket;

import com.minimarket.entity.Venta;
import com.minimarket.repository.VentaRepository;
import com.minimarket.service.impl.VentaServiceImpl;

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

public class VentaServiceImplTest {

    @Mock
    private VentaRepository ventaRepository;

    @InjectMocks
    private VentaServiceImpl ventaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void debeListarVentas() {

        List<Venta> ventas = new ArrayList<>();

        ventas.add(new Venta());

        when(ventaRepository.findAll())
                .thenReturn(ventas);

        List<Venta> resultado = ventaService.findAll();

        assertEquals(1, resultado.size());

        verify(ventaRepository).findAll();
    }

    @Test
    void debeBuscarVentaPorId() {

        Venta venta = new Venta();
        venta.setId(1L);

        when(ventaRepository.findById(1L))
                .thenReturn(Optional.of(venta));

        Venta resultado = ventaService.findById(1L);

        assertNotNull(resultado);

        verify(ventaRepository).findById(1L);
    }

    @Test
    void debeGuardarVenta() {

        Venta venta = new Venta();

        when(ventaRepository.save(venta))
                .thenReturn(venta);

        Venta resultado = ventaService.save(venta);

        assertNotNull(resultado);

        verify(ventaRepository).save(venta);
    }

    @Test
    void debeBuscarVentasPorUsuario() {

        List<Venta> ventas = new ArrayList<>();

        when(ventaRepository.findByUsuarioId(1L))
                .thenReturn(ventas);

        List<Venta> resultado = ventaService.findByUsuarioId(1L);

        assertNotNull(resultado);

        verify(ventaRepository)
                .findByUsuarioId(1L);
    }
}