package com.miapp.pedidos.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CreatePedidoRequest {
    @NotNull
    private Long clienteId;
    @NotNull
    private List<Item> items;

    public static class Item {
        @NotNull
        private Long productoId;
        @NotNull
        private Integer cantidad;
        public Long getProductoId() { return productoId; }
        public void setProductoId(Long productoId) { this.productoId = productoId; }
        public Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    }

    // getters & setters
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}
