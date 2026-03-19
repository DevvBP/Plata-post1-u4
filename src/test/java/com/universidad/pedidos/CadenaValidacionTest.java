package com.universidad.pedidos;

import com.universidad.pedidos.command.ComandoAplicarDescuento;
import com.universidad.pedidos.command.ComandoConfirmar;
import com.universidad.pedidos.command.HistorialComandos;
import com.universidad.pedidos.cor.ValidadorCredito;
import com.universidad.pedidos.cor.ValidadorMonto;
import com.universidad.pedidos.cor.ValidadorPedido;
import com.universidad.pedidos.cor.ValidadorStock;
import com.universidad.pedidos.modelo.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CadenaValidacionTest {

    private ValidadorPedido validadorBase;
    private HistorialComandos historial;

    @BeforeEach
    void setUp() {
        validadorBase = new ValidadorStock();
        validadorBase.setNext(new ValidadorMonto()).setNext(new ValidadorCredito());
        historial = new HistorialComandos();
    }

    @Test
    void testPedidoValido() {
        Pedido pedido = new Pedido(1L, 101L, 5, 8000.0, true);
        assertTrue(validadorBase.validar(pedido));
    }

    @Test
    void testRechazoPorStock() {
        Pedido pedido = new Pedido(2L, 102L, 15, 6000.0, true);
        assertFalse(validadorBase.validar(pedido));
    }

    @Test
    void testRechazoPorMonto() {
        Pedido pedido = new Pedido(3L, 103L, 5, 4000.0, true);
        assertFalse(validadorBase.validar(pedido));
    }

    @Test
    void testConfirmacionConUndo() {
        Pedido pedido = new Pedido(4L, 104L, 5, 8000.0, true);
        String estadoAnterior = pedido.getEstado();
        ComandoConfirmar comando = new ComandoConfirmar(pedido);
        
        historial.ejecutar(comando);
        assertEquals("CONFIRMADO", pedido.getEstado());

        historial.deshacer();
        assertEquals(estadoAnterior, pedido.getEstado());
    }

    @Test
    void testDescuentoConUndo() {
        Pedido pedido = new Pedido(5L, 105L, 5, 10000.0, true);
        Double totalAnterior = pedido.getTotal();
        ComandoAplicarDescuento comando = new ComandoAplicarDescuento(pedido, 20.0);
        
        historial.ejecutar(comando);
        assertEquals(8000.0, pedido.getTotal());

        historial.deshacer();
        assertEquals(totalAnterior, pedido.getTotal());
    }
}
