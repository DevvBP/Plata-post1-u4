package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class ComandoAplicarDescuento implements Comando {

    private Pedido pedido;
    private double porcentaje;
    private double totalAnterior;

    public ComandoAplicarDescuento(Pedido pedido, double porcentaje) {
        this.pedido = pedido;
        this.porcentaje = porcentaje;
    }

    @Override
    public void execute() {
        if (pedido.getTotal() != null) {
            this.totalAnterior = pedido.getTotal();
            double nuevoTotal = this.totalAnterior - (this.totalAnterior * (porcentaje / 100.0));
            pedido.setTotal(nuevoTotal);
            System.out.println("Ejecutando ComandoAplicarDescuento: Aplicado descuento de " + porcentaje + "% al pedido " + pedido.getId() + ". Nuevo total: " + nuevoTotal);
        }
    }

    @Override
    public void undo() {
        if (pedido.getTotal() != null) {
            pedido.setTotal(totalAnterior);
            System.out.println("Deshaciendo ComandoAplicarDescuento: Total del pedido " + pedido.getId() + " revertido a " + totalAnterior + ".");
        }
    }

    @Override
    public String getNombre() {
        return "Aplicar Descuento de " + porcentaje + "%";
    }
}
