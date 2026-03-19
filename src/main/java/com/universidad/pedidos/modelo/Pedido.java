package com.universidad.pedidos.modelo;

public class Pedido {
    private Long id;
    private Long productoId;
    private Integer cantidad;
    private Double total;
    private String estado = "PENDIENTE";
    private Boolean creditoOk;

    public Pedido() {}

    public Pedido(Long id, Long productoId, Integer cantidad, Double total, Boolean creditoOk) {
        this.id = id;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.total = total;
        this.creditoOk = creditoOk;
        this.estado = "PENDIENTE";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getCreditoOk() {
        return creditoOk;
    }

    public void setCreditoOk(Boolean creditoOk) {
        this.creditoOk = creditoOk;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", productoId=" + productoId +
                ", cantidad=" + cantidad +
                ", total=" + total +
                ", estado='" + estado + '\'' +
                ", creditoOk=" + creditoOk +
                '}';
    }
}
