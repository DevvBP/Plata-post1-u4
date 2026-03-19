package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class ComandoConfirmar implements Comando {

    private Pedido pedido;
    private String estadoAnterior;

    public ComandoConfirmar(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void execute() {
        this.estadoAnterior = pedido.getEstado();
        pedido.setEstado("CONFIRMADO");
        System.out.println("Ejecutando ComandoConfirmar: Pedido " + pedido.getId() + " confirmado.");
    }

    @Override
    public void undo() {
        pedido.setEstado(estadoAnterior);
        System.out.println("Deshaciendo ComandoConfirmar: Pedido " + pedido.getId() + " revertido a estado " + estadoAnterior + ".");
    }

    @Override
    public String getNombre() {
        return "Confirmar Pedido";
    }
}
