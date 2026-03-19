package com.universidad.pedidos;

import com.universidad.pedidos.command.ComandoAplicarDescuento;
import com.universidad.pedidos.command.ComandoConfirmar;
import com.universidad.pedidos.command.HistorialComandos;
import com.universidad.pedidos.cor.ValidadorCredito;
import com.universidad.pedidos.cor.ValidadorMonto;
import com.universidad.pedidos.cor.ValidadorPedido;
import com.universidad.pedidos.cor.ValidadorStock;
import com.universidad.pedidos.modelo.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApp implements CommandLineRunner {

    @Autowired
    private HistorialComandos historial;

    public static void main(String[] args) {
        SpringApplication.run(PedidosApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Iniciando Sistema de Pedidos ===");

        // 1. Configurar Cadena de Responsabilidad (CoR)
        ValidadorPedido validadorBase = new ValidadorStock();
        validadorBase.setNext(new ValidadorMonto()).setNext(new ValidadorCredito());

        // 2. Procesar Pedido Válido
        System.out.println("\n--- Procesando Pedido 1 (Válido) ---");
        Pedido pedido1 = new Pedido(1L, 101L, 5, 8000.0, true);
        System.out.println("Estado inicial: " + pedido1);

        if (validadorBase.validar(pedido1)) {
            System.out.println("Pedido 1 validado exitosamente. Procediendo con comandos...");
            
            // Ejecutar Confirmación
            historial.ejecutar(new ComandoConfirmar(pedido1));
            System.out.println("Después de confirmar: " + pedido1);
            
            // Ejecutar Descuento
            historial.ejecutar(new ComandoAplicarDescuento(pedido1, 10.0));
            System.out.println("Después de descuento: " + pedido1);
            
            // Deshacer el último comando (Descuento)
            System.out.println("-> Deshaciendo última acción...");
            historial.deshacer();
            System.out.println("Después de deshacer descuento: " + pedido1);
        }

        // 3. Procesar Pedido Inválido (falla por stock)
        System.out.println("\n--- Procesando Pedido 2 (Inválido por Stock) ---");
        Pedido pedido2 = new Pedido(2L, 102L, 15, 6000.0, true);
        if (!validadorBase.validar(pedido2)) {
            System.out.println("El Pedido 2 no pasó las validaciones.");
        }

        System.out.println("=== Fin del Sistema de Pedidos ===");
    }
}
