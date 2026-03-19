package com.universidad.pedidos.command;

import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;

@Component
public class HistorialComandos {

    private final Deque<Comando> historialRevertir = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.execute();
        historialRevertir.push(comando);
    }

    public void deshacer() {
        if (!historialRevertir.isEmpty()) {
            Comando comando = historialRevertir.pop();
            comando.undo();
        } else {
            System.out.println("No hay comandos para deshacer.");
        }
    }

    public boolean hasComandos() {
        return !historialRevertir.isEmpty();
    }
}
