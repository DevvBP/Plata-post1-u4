package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorCredito extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getCreditoOk() == null || !pedido.getCreditoOk()) {
            System.out.println("ValidadorCredito: Pedido " + pedido.getId() + " rechazado. El cliente no tiene crédito disponible.");
            return false;
        }
        System.out.println("ValidadorCredito: Crédito validado para el pedido " + pedido.getId() + ".");
        return delegar(pedido);
    }
}
