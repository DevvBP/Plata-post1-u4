package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorStock extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getCantidad() != null && pedido.getCantidad() > 10) {
            System.out.println("ValidadorStock: Pedido " + pedido.getId() + " rechazado. Excede el límite de stock de 10 unidades.");
            return false;
        }
        System.out.println("ValidadorStock: Stock disponible para el pedido " + pedido.getId() + ".");
        return delegar(pedido);
    }
}
