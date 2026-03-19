package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorMonto extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getTotal() != null && pedido.getTotal() < 5000.0) {
            System.out.println("ValidadorMonto: Pedido " + pedido.getId() + " rechazado. El monto es inferior al mínimo de 5000.0.");
            return false;
        }
        System.out.println("ValidadorMonto: Monto validado para el pedido " + pedido.getId() + ".");
        return delegar(pedido);
    }
}
